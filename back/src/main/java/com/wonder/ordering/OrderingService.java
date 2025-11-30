package com.wonder.ordering;

import com.wonder.appUser.AppUser;
import com.wonder.appUser.UserService;
import com.wonder.enums.OrderingStatus;
import com.wonder.enums.Role;
import com.wonder.system.exception.ObjectNotFoundException;
import com.wonder.toy.ToyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderingService {

    private final OrderingRepository repository;
    private final ToyService toyService;
    private final UserService userService;

    public List<Ordering> findAll() {
        AppUser user = userService.getCurrentUser();
        if (user.getRole() == Role.MANAGER) return repository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        return user.getOrderings();
    }

    public List<Ordering> findAllByStatus(OrderingStatus status) {
        return repository.findAllByStatus(status);
    }

    public Ordering find(String id) {
        return repository.findById(Long.parseLong(id)).orElseThrow(() -> new ObjectNotFoundException("Не найдена заявка по ИД: " + id));
    }

    public Ordering save(Ordering ordering, String toyId) {
        ordering.setOwner(userService.getCurrentUser());
        ordering.setToy(toyService.find(toyId));
        return repository.save(ordering);
    }

    public Ordering reject(String id) {
        Ordering ordering = find(id);
        ordering.setStatus(OrderingStatus.REJECT);
        return repository.save(ordering);
    }

    public Ordering confirmed(String id) {
        Ordering ordering = find(id);
        ordering.setStatus(OrderingStatus.CONFIRMED);
        System.out.println(ordering.getOwner().getOrderingsDiscount().size() % 2 == 0);
        ordering.setDiscount(ordering.getOwner().getOrderingsDiscount().size() % 2 == 0);
        return repository.save(ordering);
    }

    public Ordering delivered(String id) {
        Ordering ordering = find(id);
        ordering.setStatus(OrderingStatus.DELIVERED);
        return repository.save(ordering);
    }

    public Ordering done(String id) {
        Ordering ordering = find(id);
        ordering.setStatus(OrderingStatus.DONE);
        return repository.save(ordering);
    }

}
