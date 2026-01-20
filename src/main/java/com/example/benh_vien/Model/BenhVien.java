package com.example.benh_vien.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "benh_vien")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class BenhVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ten_benh_vien")
    private String tenBenhVien;

    @Column(name = "dia_chi")
    private String diaChi;
}

