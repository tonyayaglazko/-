package com.wonder.toy.converter;

import com.wonder.toy.Toy;
import com.wonder.toy.ToyDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ToyToToyDtoConverter implements Converter<Toy, ToyDto> {
    @Override
    public ToyDto convert(Toy source) {
        return new ToyDto(
                source.getId(),
                source.getName(),
                source.getPrice(),
                source.getAge(),
                source.getWarranty(),
                source.getDescription(),
                source.getImg(),
                source.getDoneCount(),
                source.getDonePrice()
        );
    }
}
