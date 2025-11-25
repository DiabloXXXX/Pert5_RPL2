/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pert5_rpl.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author yugii
 */

@Entity
@Table(name = "mahasiswa")
public class ModelMahasiswa {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    
    @Column (name = "npm", nullable = false, length = 10)
    private String npm;
    
    @Column (name = "nama", nullable = false, length = 50)
    private String nama;
    
    @Column (name = "semester", nullable = false, length = 2)
    private int semester;
    
    @Column (name = "ipk", nullable = false, length = 4)
    private float ipk;   
    
    public ModelMahasiswa(){
        
    }
    
    public ModelMahasiswa (int id, String npm, String nama, int semester, float ipk){
        this.id = id;
        this.npm = npm;
        this.nama = nama;
        this.semester = semester;
        this.ipk = ipk;
    }


 @Override
    public String toString() {
        return "Mahasiswa{" +
                "id=" + id +
                ", nama='" + npm + '\'' +
                ", nama='" + nama + '\'' +
                ", nama='" + semester + '\'' +
                ", jurusan='" + ipk + '\'' +
                '}';
    }
}
