package com.wonder.toy.converter;

import com.wonder.toy.Toy;
import com.wonder.toy.ToyDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ToyDtoToToyConverter implements Converter<ToyDto, Toy> {
    @Override
    public Toy convert(ToyDto source) {
        return new Toy(
                source.name(),
                source.price(),
                source.age(),
                source.warranty(),
                source.description()
        );
    }
}
