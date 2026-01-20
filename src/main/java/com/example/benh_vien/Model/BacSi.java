package com.example.benh_vien.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "bac_si")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class BacSi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ten_bac_si")
    private String tenBacSi;

    @Column(name = "tuoi")
    private Integer tuoi;

    @Column(name = "gioi_tinh")
    private Boolean gioiTinh;

    @ManyToOne
    @JoinColumn(name = "benh_vien_id", referencedColumnName = "id")
    private BenhVien benhVien;
}
