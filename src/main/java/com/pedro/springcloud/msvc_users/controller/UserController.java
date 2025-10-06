package com.pedro.springcloud.msvc_users.controller;
import java.util.Arrays;
import java.util.Calendar;
import static java.util.Calendar.HOUR_OF_DAY;
import static java.util.Calendar.MILLISECOND;
import static java.util.Calendar.MINUTE;
import static java.util.Calendar.SECOND;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pedro.springcloud.msvc_users.model.User;
@RestController
@RequestMapping("/api/users")
public class UserController {
    @Value("${server.port}")
    private int port;

    private Date date(int y, int m, int d) {
        Calendar c = new GregorianCalendar(y, m - 1, d);
        c.set(HOUR_OF_DAY, 0); c.set(MINUTE, 0); c.set(SECOND, 0); c.set(MILLISECOND, 0);
        return c.getTime();
    }
    @GetMapping
    public List<User> list() {
        return Arrays.asList(
            new User(1L, "10110607", "Lucas", "Ocampos", date(1990, 1, 10), port),
            new User(2L, "38950195", "Hugo", "Perez",  date(1995, 6, 20), port),
            new User(3L, "46827856", "Cristina",  "Uribe",  date(2000, 12, 5), port)
        );}
    @GetMapping("/{id}")
    public ResponseEntity<User> detail(@PathVariable Long id) {
        return list().stream()
                .filter(u -> Objects.equals(u.getId(), id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
