package com.fittracker.fittrackerapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Treino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String exercicio;
    private int series;
    private int repeticoes;
    private int descanso;
    private String status;

    public Treino() {}

    public Treino(String exercicio, int series, int repeticoes, int descanso, String status) {
        this.exercicio = exercicio;
        this.series = series;
        this.repeticoes = repeticoes;
        this.descanso = descanso;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getExercicio() { return exercicio; }
    public void setExercicio(String exercicio) { this.exercicio = exercicio; }

    public int getSeries() { return series; }
    public void setSeries(int series) { this.series = series; }

    public int getRepeticoes() { return repeticoes; }
    public void setRepeticoes(int repeticoes) { this.repeticoes = repeticoes; }

    public int getDescanso() { return descanso; }
    public void setDescanso(int descanso) { this.descanso = descanso; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
