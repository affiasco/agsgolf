package com.fiasco.agsproducts.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "golf_club")
public class GolfClub extends Product {

    @Min(1)
    @Column(name = "club_loft")
    private Double clubLoft;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "shaft_type")
    private ShaftType shaftType;

    @Min(1)
    @Column(name = "club_length")
    private Double clubLength;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "club_type", nullable = false)
    private ClubType clubType;

    public GolfClub() {
    }

    public GolfClub(Double clubLoft, ShaftType shaftType, Double clubLength, ClubType clubType) {
        this.clubLoft = clubLoft;
        this.shaftType = shaftType;
        this.clubLength = clubLength;
        this.clubType = clubType;
    }
}
