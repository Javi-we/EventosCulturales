/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventos;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author ASUS VIVOBOOK PRO
 */
@Entity
@Table(name = "evento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Evento.findAll", query = "SELECT e FROM Evento e"),
    @NamedQuery(name = "Evento.findByIdEvento", query = "SELECT e FROM Evento e WHERE e.idEvento = :idEvento"),
    @NamedQuery(name = "Evento.findByNombre", query = "SELECT e FROM Evento e WHERE e.nombre = :nombre"),
    @NamedQuery(name = "Evento.findByTipo", query = "SELECT e FROM Evento e WHERE e.tipo = :tipo"),
    @NamedQuery(name = "Evento.findByLugar", query = "SELECT e FROM Evento e WHERE e.lugar = :lugar"),
    @NamedQuery(name = "Evento.findByCiudad", query = "SELECT e FROM Evento e WHERE e.ciudad = :ciudad"),
    @NamedQuery(name = "Evento.findByCapacidadTotal", query = "SELECT e FROM Evento e WHERE e.capacidadTotal = :capacidadTotal"),
    @NamedQuery(name = "Evento.findByEstado", query = "SELECT e FROM Evento e WHERE e.estado = :estado")})
public class Evento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evento")
    private Integer idEvento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nombre")
    private String nombre;
    @Lob
    @Size(max = 65535)
    @Column(name = "descripcion")
    private String descripcion;
    @Size(max = 50)
    @Column(name = "tipo")
    private String tipo;
    @Size(max = 100)
    @Column(name = "lugar")
    private String lugar;
    @Size(max = 50)
    @Column(name = "ciudad")
    private String ciudad;
    @Column(name = "capacidad_total")
    private Integer capacidadTotal;
    @Size(max = 20)
    @Column(name = "estado")
    private String estado;
    @JoinColumn(name = "id_organizador", referencedColumnName = "id_usuario")
    @ManyToOne
    private Usuario idOrganizador;
    @OneToMany(mappedBy = "idEvento")
    private Collection<Patrocinio> patrocinioCollection;
    @OneToMany(mappedBy = "idEvento")
    private Collection<Resena> resenaCollection;
    @OneToMany(mappedBy = "idEvento")
    private Collection<Presentacion> presentacionCollection;
    @OneToMany(mappedBy = "idEvento")
    private Collection<Fechaevento> fechaeventoCollection;
    @OneToMany(mappedBy = "idEvento")
    private Collection<Tipoboleto> tipoboletoCollection;

    public Evento() {
    }

    public Evento(Integer idEvento) {
        this.idEvento = idEvento;
    }

    public Evento(Integer idEvento, String nombre) {
        this.idEvento = idEvento;
        this.nombre = nombre;
    }

    public Integer getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(Integer idEvento) {
        this.idEvento = idEvento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public Integer getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(Integer capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Usuario getIdOrganizador() {
        return idOrganizador;
    }

    public void setIdOrganizador(Usuario idOrganizador) {
        this.idOrganizador = idOrganizador;
    }

    @XmlTransient
    public Collection<Patrocinio> getPatrocinioCollection() {
        return patrocinioCollection;
    }

    public void setPatrocinioCollection(Collection<Patrocinio> patrocinioCollection) {
        this.patrocinioCollection = patrocinioCollection;
    }

    @XmlTransient
    public Collection<Resena> getResenaCollection() {
        return resenaCollection;
    }

    public void setResenaCollection(Collection<Resena> resenaCollection) {
        this.resenaCollection = resenaCollection;
    }

    @XmlTransient
    public Collection<Presentacion> getPresentacionCollection() {
        return presentacionCollection;
    }

    public void setPresentacionCollection(Collection<Presentacion> presentacionCollection) {
        this.presentacionCollection = presentacionCollection;
    }

    @XmlTransient
    public Collection<Fechaevento> getFechaeventoCollection() {
        return fechaeventoCollection;
    }

    public void setFechaeventoCollection(Collection<Fechaevento> fechaeventoCollection) {
        this.fechaeventoCollection = fechaeventoCollection;
    }

    @XmlTransient
    public Collection<Tipoboleto> getTipoboletoCollection() {
        return tipoboletoCollection;
    }

    public void setTipoboletoCollection(Collection<Tipoboleto> tipoboletoCollection) {
        this.tipoboletoCollection = tipoboletoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEvento != null ? idEvento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Evento)) {
            return false;
        }
        Evento other = (Evento) object;
        if ((this.idEvento == null && other.idEvento != null) || (this.idEvento != null && !this.idEvento.equals(other.idEvento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "eventos.Evento[ idEvento=" + idEvento + " ]";
    }
    
}
