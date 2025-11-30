package com.wonder.toy;

import com.wonder.system.Result;
import com.wonder.system.StatusCode;
import com.wonder.toy.converter.ToyDtoToToyConverter;
import com.wonder.toy.converter.ToyToToyDtoConverter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.stream.Collectors;

import static com.wonder.util.Global.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/toys")
public class ToyController {

    private final ToyService service;
    private final ToyToToyDtoConverter toDtoConverter;
    private final ToyDtoToToyConverter toConverter;

    @GetMapping
    public Result findAll() {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Find All",
                service.findAll().stream().map(toDtoConverter::convert).collect(Collectors.toList())
        );
    }

    @GetMapping("/{id}")
    @Secured({ADMIN, MANAGER, USER})
    public Result find(@PathVariable String id) {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Find",
                toDtoConverter.convert(service.find(id))
        );
    }

    @PostMapping
    @Secured({MANAGER})
    public Result save(@Valid @RequestBody ToyDto saveDto) {
        Toy save = toConverter.convert(saveDto);
        Toy saved = service.save(save);
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Save",
                toDtoConverter.convert(saved)
        );
    }

    @PutMapping("/{id}")
    @Secured({MANAGER})
    public Result update(@PathVariable String id, @Valid @RequestBody ToyDto updateDto) {
        Toy update = toConverter.convert(updateDto);
        Toy updated = service.update(id, update);
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Update",
                toDtoConverter.convert(updated)
        );
    }

    @PatchMapping("/{id}/img")
    @Secured({MANAGER})
    public Result updateImg(@PathVariable String id, @RequestParam MultipartFile files) {
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Update Img",
                toDtoConverter.convert(service.updateImg(id, files))
        );
    }

    @DeleteMapping("/{id}")
    @Secured({MANAGER})
    public Result delete(@PathVariable String id) {
        service.delete(id);
        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Delete"
        );
    }

}
