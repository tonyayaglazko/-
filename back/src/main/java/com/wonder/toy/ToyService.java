package com.wonder.toy;

import com.wonder.system.exception.BadRequestException;
import com.wonder.system.exception.ObjectNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import static com.wonder.util.Global.saveFile;

@Service
@RequiredArgsConstructor
public class ToyService {

    private final ToyRepository repository;

    public List<Toy> findAll() {
        return repository.findAll();
    }

    public Toy find(String id) {
        return repository.findById(Long.parseLong(id)).orElseThrow(() -> new ObjectNotFoundException("Не найдена игрушка по ИД: " + id));
    }

    public Toy save(Toy save) {
        return repository.save(save);
    }

    public Toy update(String id, Toy update) {
        Toy old = find(id);
        old.update(update);
        return repository.save(old);
    }

    public Toy updateImg(String id, MultipartFile img) {
        Toy toy = find(id);
        try {
            if (img != null && !Objects.requireNonNull(img.getOriginalFilename()).isEmpty()) {
                toy.setImg(saveFile(img, "toy"));
            } else throw new IOException();
        } catch (IOException e) {
            if (toy.getImg().isEmpty()) repository.deleteById(toy.getId());
            throw new BadRequestException("Некорректное изображение");
        }
        return repository.save(toy);
    }

    public void delete(String id) {
        Toy toy = find(id);
        repository.deleteById(toy.getId());
    }

}
