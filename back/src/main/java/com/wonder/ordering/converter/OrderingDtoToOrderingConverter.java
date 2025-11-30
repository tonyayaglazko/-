package com.wonder.ordering.converter;

import com.wonder.ordering.Ordering;
import com.wonder.ordering.OrderingDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class OrderingDtoToOrderingConverter implements Converter<OrderingDto, Ordering> {
    @Override
    public Ordering convert(OrderingDto source) {
        return new Ordering(
                source.address(),
                source.date(),
                source.contact()
        );
    }
}
