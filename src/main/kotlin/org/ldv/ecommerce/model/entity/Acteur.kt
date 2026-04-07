package org.ldv.ecommerce.model.entity

import jakarta.persistence.*

@Entity
class Acteur(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Long? = null,
    var nom: String,
    var prenom: String,


    @ManyToMany(mappedBy = "distribution")
    var films: MutableList<Film> = mutableListOf()
    ) {}