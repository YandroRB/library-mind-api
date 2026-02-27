package com.yandrocode.sisbook.model;

import com.yandrocode.sisbook.enums.EstadoPrestamo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="book_id")
    private Book book;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id")
    private Profile profile;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    @Enumerated(EnumType.STRING)
    private EstadoPrestamo estadoPrestamo;

    @PrePersist
    protected void onSaveState(){
        if(this.estadoPrestamo == null){
            this.estadoPrestamo = EstadoPrestamo.ACTIVO;
        }

    }
}
