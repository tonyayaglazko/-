package com.wonder.store;

import com.wonder.store.converter.StoreDtoToStoreConverter;
import com.wonder.store.converter.StoreToStoreDtoConverter;
import com.wonder.system.Result;
import com.wonder.system.StatusCode;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.stream.Collectors;

import static com.wonder.util.Global.ADMIN;

@RestController
@RequiredArgsConstructor
@RequestMapping("/stores")
public class StoreController {

    private final StoreService service;
    private final StoreToStoreDtoConverter toDtoConverter;
    private final StoreDtoToStoreConverter toConverter;

    @GetMapping
    public Result findAll() {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Find All",
                service.findAll().stream().map(toDtoConverter::convert).collect(Collectors.toList())
        );
    }

    @PostMapping
    @Secured({ADMIN})
    public Result save(@Valid @RequestBody StoreDto saveDto) {
        Store save = toConverter.convert(saveDto);
        Store saved = service.save(save);
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Save",
                toDtoConverter.convert(saved)
        );
    }

    @PatchMapping("/{id}/img")
    @Secured({ADMIN})
    public Result updateImg(@PathVariable String id, @RequestParam MultipartFile files) {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Update Img",
                toDtoConverter.convert(service.updateImg(id, files))
        );
    }

    @DeleteMapping("/{id}")
    @Secured({ADMIN})
    public Result delete(@PathVariable String id) {
        service.delete(id);
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Delete"
        );
    }

}
