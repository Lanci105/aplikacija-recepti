package backend;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "priljubljen_recept", uniqueConstraints = @UniqueConstraint(columnNames = {"uporabnik_id", "recept_id"}))
public class PriljubljenRecept {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "uporabnik_id", nullable = false)
    private Uporabnik uporabnik;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recept_id", nullable = false)
    private Recept recept;

    protected PriljubljenRecept() { }

    public PriljubljenRecept(Uporabnik uporabnik, Recept recept) {
        this.uporabnik = uporabnik;
        this.recept = recept;
    }

    public Long getId() { return id; }
    public Recept getRecept() { return recept; }
}
