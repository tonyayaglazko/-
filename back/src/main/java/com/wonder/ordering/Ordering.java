package com.wonder.ordering;

import com.wonder.appUser.AppUser;
import com.wonder.enums.OrderingStatus;
import com.wonder.toy.Toy;
import com.wonder.util.Global;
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
public class Ordering implements Serializable {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "ordering_g")
    @SequenceGenerator(name = "ordering_g", sequenceName = "ordering_seq", allocationSize = 1)
    private Long id;

    private String address;
    private String date;
    private String contact;
    private float price;

    private boolean discount = false;

    @Enumerated(EnumType.STRING)
    private OrderingStatus status = OrderingStatus.WAITING;

    @ManyToOne
    private Toy toy;
    @ManyToOne
    private AppUser owner;

    public Ordering(String address, String date, String contact) {
        this.address = address;
        this.date = date;
        this.contact = contact;
    }

    public void setToy(Toy toy) {
        this.toy = toy;
        this.price = toy.getPrice();
    }

    public float getPrice() {
        if (discount) return Global.round((float) (price * 0.95));
        return price;
    }
}