package com.wonder.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;

@AllArgsConstructor
@Getter
public enum OrderingStatus {
    WAITING("Ожидание"),

    CONFIRMED("Подтверждено"),
    DELIVERED("Доставлено"),
    DONE("Выполнено"),

    REJECT("Отказано"),
    ;

    private final String name;

}

