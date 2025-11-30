package com.wonder.store;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Store implements Serializable {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "store_g")
    @SequenceGenerator(name = "store_g", sequenceName = "store_seq", allocationSize = 1)
    private Long id;

    private String name;
    private String address;
    private String tel;
    private String timeStart;
    private String timeStop;
    
    @Column(length = 1000)
    private String img = "";

    public Store(String name, String address, String tel, String timeStart, String timeStop) {
        this.name = name;
        this.address = address;
        this.tel = tel;
        this.timeStart = timeStart;
        this.timeStop = timeStop;
    }

    public void update(Store update) {
        this.name = update.getName();
        this.address = update.getAddress();
        this.tel = update.getTel();
        this.timeStart = update.getTimeStart();
        this.timeStop = update.getTimeStop();
    }
}