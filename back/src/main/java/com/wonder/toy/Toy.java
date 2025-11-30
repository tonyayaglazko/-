package com.wonder.toy;

import com.wonder.enums.OrderingStatus;
import com.wonder.ordering.Ordering;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Toy implements Serializable {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "tou_g")
    @SequenceGenerator(name = "tou_g", sequenceName = "tou_seq", allocationSize = 1)
    private Long id;

    private String name;
    private float price;
    private int age;
    private int warranty;

    @Column(length = 5000)
    private String description;

    @Column(length = 1000)
    private String img = "";

    @OneToMany(mappedBy = "toy", cascade = CascadeType.ALL)
    private List<Ordering> orderings = new ArrayList<>();

    public Toy(String name, float price, int age, int warranty, String description) {
        this.name = name;
        this.price = price;
        this.age = age;
        this.warranty = warranty;
        this.description = description;
    }

    public void update(Toy update) {
        this.name = update.getName();
        this.price = update.getPrice();
        this.age = update.getAge();
        this.warranty = update.getWarranty();
        this.description = update.getDescription();
    }

    public int getDoneCount() {
        return orderings.stream().filter(ordering -> ordering.getStatus() == OrderingStatus.DONE).toList().size();
    }

    public float getDonePrice() {
        return orderings.stream().reduce(0f, (i, ordering) -> {
            if (ordering.getStatus() == OrderingStatus.DONE) return i + ordering.getPrice();
            return i;
        }, Float::sum);
    }

}