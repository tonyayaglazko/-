package com.wonder.store.converter;

import com.wonder.store.Store;
import com.wonder.store.StoreDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StoreToStoreDtoConverter implements Converter<Store, StoreDto> {
    @Override
    public StoreDto convert(Store source) {
        return new StoreDto(
                source.getId(),
                source.getName(),
                source.getAddress(),
                source.getTel(),
                source.getTimeStart(),
                source.getTimeStop(),
                source.getImg()
        );
    }
}
