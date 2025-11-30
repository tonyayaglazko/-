package com.wonder.ordering;

import com.wonder.ordering.converter.OrderingDtoToOrderingConverter;
import com.wonder.ordering.converter.OrderingToOrderingDtoConverter;
import com.wonder.system.Result;
import com.wonder.system.StatusCode;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

import static com.wonder.util.Global.MANAGER;
import static com.wonder.util.Global.USER;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orderings")
public class OrderingController {

    private final OrderingService service;
    private final OrderingToOrderingDtoConverter toDtoConverter;
    private final OrderingDtoToOrderingConverter toConverter;

    @GetMapping
    @Secured({MANAGER, USER})
    public Result findAll() {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Find All",
                service.findAll().stream().map(toDtoConverter::convert).collect(Collectors.toList())
        );
    }

    @PostMapping
    @Secured({USER})
    public Result save(@Valid @RequestBody OrderingDto saveDto, @RequestParam String toyId) {
        Ordering save = toConverter.convert(saveDto);
        Ordering saved = service.save(save, toyId);
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Save",
                toDtoConverter.convert(saved)
        );
    }

    @GetMapping("/{id}/reject")
    @Secured({USER})
    public Result reject(@PathVariable String id) {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Reject",
                toDtoConverter.convert(service.reject(id))
        );
    }

    @GetMapping("/{id}/confirmed")
    @Secured({MANAGER})
    public Result confirmed(@PathVariable String id) {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Confirmed",
                toDtoConverter.convert(service.confirmed(id))
        );
    }

    @GetMapping("/{id}/delivered")
    @Secured({MANAGER})
    public Result delivered(@PathVariable String id) {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Delivered",
                toDtoConverter.convert(service.delivered(id))
        );
    }

    @GetMapping("/{id}/done")
    @Secured({USER})
    public Result done(@PathVariable String id) {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Done",
                toDtoConverter.convert(service.done(id))
        );
    }

}
