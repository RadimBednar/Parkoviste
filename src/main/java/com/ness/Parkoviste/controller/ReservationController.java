package com.ness.Parkoviste.controller;

import com.ness.Parkoviste.model.Reservation;
import com.ness.Parkoviste.repository.ReservationJdbcRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationJdbcRepository repo;

    public ReservationController(ReservationJdbcRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Reservation> all() {
        return repo.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation create(@RequestBody Reservation r) {
        if (r.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId je povinné");
        }
        if (r.getSpotCode() == null || r.getSpotCode().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "spotCode je povinné");
        }
        LocalDateTime s = r.getStartTime();
        LocalDateTime e = r.getEndTime();
        if (s == null || e == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "startTime a endTime jsou povinné");
        }
        if (!e.isAfter(s)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "endTime musí být po startTime");
        }

        if (repo.existsOverlap(r.getSpotCode(), s, e)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Termín už je obsazen");
        }

        try {
            return repo.insert(r);
        } catch (DataIntegrityViolationException ex) {
            // typicky porušení FK (user neexistuje)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Nesprávné vstupní údaje (uživatel nemusí existovat)", ex);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Nepodařilo se uložit rezervaci", ex);
        }
    }

    @GetMapping("/{id}")
    public Reservation one(@PathVariable long id) {
        var r = repo.findById(id);
        if (r == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation " + id + " not found");
        return r;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        if (repo.deleteById(id) == 0)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation " + id + " not found");
    }
}
