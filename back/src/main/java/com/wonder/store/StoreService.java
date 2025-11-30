package com.wonder.store;

import com.wonder.system.exception.BadRequestException;
import com.wonder.system.exception.ObjectNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import static com.wonder.util.Global.saveFile;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreRepository repository;

    public List<Store> findAll() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public Store find(String id) {
        return repository.findById(Long.parseLong(id)).orElseThrow(() -> new ObjectNotFoundException("Не найдена информация о магазине по ИД: " + id));
    }

    public Store save(Store save) {
        return repository.save(save);
    }

    public Store update(String id, Store update) {
        Store old = find(id);
        old.update(update);
        return repository.save(update);
    }

    public Store updateImg(String id, MultipartFile img) {
        Store store = find(id);
        try {
            if (img != null && !Objects.requireNonNull(img.getOriginalFilename()).isEmpty()) {
                store.setImg(saveFile(img, "store"));
            } else throw new IOException();
        } catch (IOException e) {
            if (store.getImg().isEmpty()) repository.deleteById(store.getId());
            throw new BadRequestException("Некорректное изображение");
        }
        return repository.save(store);
    }

    public void delete(String id) {
        Store store = find(id);
        repository.deleteById(store.getId());
    }
}
