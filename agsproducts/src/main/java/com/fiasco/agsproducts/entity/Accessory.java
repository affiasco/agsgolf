package com.fiasco.agsproducts.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "accessory")
public class Accessory extends Product{

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "accessory_type")
    private AccessoryType accessoryType;

    public Accessory(){}

    public Accessory(AccessoryType accessoryType) {
        this.accessoryType = accessoryType;
    }
}
