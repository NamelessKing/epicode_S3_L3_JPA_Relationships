package org.example.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "eventi")
public class Evento {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "titolo", nullable = false)
    private String titolo;

    @Column(name = "data_evento", nullable = false)
    private LocalDate dataEvento;

    @Column(name = "descrizione")
    private String descrizione;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_evento", nullable = false)
    private TipoEvento tipoEvento;

    @Column(name = "numero_massimo_partecipanti", nullable = false)
    private int numeroMassimoPartecipanti;

    /**
     * MANY Eventi -> ONE Location
     * La FK sta nella tabella "eventi" come colonna "location_id".
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    protected Evento() {}

    public Evento(String titolo,
                  LocalDate dataEvento,
                  String descrizione,
                  TipoEvento tipoEvento,
                  int numeroMassimoPartecipanti,
                  Location location) {
        this.id = UUID.randomUUID(); // Generazione UUID lato applicazione
        this.titolo = titolo;
        this.dataEvento = dataEvento;
        this.descrizione = descrizione;
        this.tipoEvento = tipoEvento;
        this.numeroMassimoPartecipanti = numeroMassimoPartecipanti;
        this.location = location;
    }

    // Getter
    public UUID getId() { return id; }

    public String getTitolo() { return titolo; }
    public LocalDate getDataEvento() { return dataEvento; }
    public String getDescrizione() { return descrizione; }
    public TipoEvento getTipoEvento() { return tipoEvento; }
    public int getNumeroMassimoPartecipanti() { return numeroMassimoPartecipanti; }
    public Location getLocation() { return location; }

    // Setter
    public void setTitolo(String titolo) { this.titolo = titolo; }
    public void setDataEvento(LocalDate dataEvento) { this.dataEvento = dataEvento; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }
    public void setTipoEvento(TipoEvento tipoEvento) { this.tipoEvento = tipoEvento; }
    public void setNumeroMassimoPartecipanti(int numeroMassimoPartecipanti) {
        this.numeroMassimoPartecipanti = numeroMassimoPartecipanti;
    }
    public void setLocation(Location location) { this.location = location; }

    @Override
    public String toString() {
        return "Evento{" +
                "id=" + id +
                ", titolo='" + titolo + '\'' +
                ", dataEvento=" + dataEvento +
                ", descrizione='" + descrizione + '\'' +
                ", tipoEvento=" + tipoEvento +
                ", numeroMassimoPartecipanti=" + numeroMassimoPartecipanti +
                '}';
    }
}
