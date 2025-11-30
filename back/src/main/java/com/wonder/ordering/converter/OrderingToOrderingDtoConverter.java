package com.wonder.ordering.converter;

import com.wonder.ordering.Ordering;
import com.wonder.ordering.OrderingDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class OrderingToOrderingDtoConverter implements Converter<Ordering, OrderingDto> {
    @Override
    public OrderingDto convert(Ordering source) {
        return new OrderingDto(
                source.getId(),
                source.getAddress(),
                source.getDate(),
                source.getContact(),
                source.getPrice(),
                source.isDiscount(),
                source.getStatus().name(),
                source.getStatus().getName(),
                source.getToy().getId(),
                source.getToy().getName(),
                source.getToy().getImg(),
                source.getOwner().getId(),
                source.getOwner().getUsername()
        );
    }
}
