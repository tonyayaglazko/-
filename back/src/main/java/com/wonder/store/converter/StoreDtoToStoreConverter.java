package com.wonder.store.converter;

import com.wonder.store.Store;
import com.wonder.store.StoreDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StoreDtoToStoreConverter implements Converter<StoreDto, Store> {
    @Override
    public Store convert(StoreDto source) {
        return new Store(
                source.name(),
                source.address(),
                source.tel(),
                source.timeStart(),
                source.timeStop()
        );
    }
}
