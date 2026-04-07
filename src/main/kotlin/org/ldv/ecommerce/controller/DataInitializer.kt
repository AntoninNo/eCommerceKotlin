package org.ldv.ecommerce.controller

import ActeurDAO
import org.ldv.ecommerce.model.dao.AvisDAO
import org.ldv.ecommerce.model.dao.CommandeDAO
import org.ldv.ecommerce.model.dao.FilmDAO
import org.ldv.ecommerce.model.dao.GenreDAO
import org.ldv.ecommerce.model.dao.RealisateurDAO
import org.ldv.ecommerce.model.dao.RoleDAO
import org.ldv.ecommerce.model.dao.UtilisateurDAO
import org.ldv.ecommerce.model.entity.Acteur
import org.ldv.ecommerce.model.entity.Film
import org.ldv.ecommerce.model.entity.Genre
import org.ldv.ecommerce.model.entity.Role
import org.ldv.ecommerce.model.entity.Utilisateur
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.*

@Component
class DataInitializer(
    private val avisDAO: AvisDAO,
    private val commandeDAO: CommandeDAO,
    private val realisateurDAO: RealisateurDAO,
    private val roleDAO: RoleDAO,
    private val genreDAO: GenreDAO,
    private val filmDAO: FilmDAO,
    private val utilisateurDAO: UtilisateurDAO,
    private val passwordEncoder: PasswordEncoder
) : CommandLineRunner {

    override fun run(vararg args: String?) {

        // Vérifie si la base contient déjà des données
        if (genreDAO.count() > 0 || filmDAO.count() > 0) {
            println("ℹ️ Données déjà présentes, initialisation ignorée.")
            return
        }

        println("🚀 Initialisation des données...")

        // === Genres ===
        val genreAction = Genre(nom = "Action")
        val genreComedie = Genre(nom = "Comédie")
        val genreDrame = Genre(nom = "Drame")

        genreDAO.saveAll(listOf(genreAction, genreComedie, genreDrame))

        // === Films ===
        val filmDjango = Film(
            nom = "Django Unchained",
            synopsis = "Deux ans avant la Guerre civile, un ancien esclave du nom de Django s'associe avec un chasseur de primes d'origine allemande qui l'a libéré...",
            prix = 12,
            affiche = "https://m.media-amazon.com/images/I/71rniWPOkXL._AC_SY679_.jpg",
            distribution = mutableListOf(
                Acteur(nom = "Waltz", prenom = "Christoph"),
                Acteur(nom = "Tarantino", prenom = "Quentin"),
                Acteur(nom = "Foxx", prenom = "Jamie")
            )
        )

        // === Sauvegarde des films ===
        filmDAO.saveAll(listOf(filmDjango))

        println("✅ Données initiales insérées : ${genreDAO.count()} catégories, ${filmDAO.count()} films.")

        // === Rôles ===
        val roleAdmin = Role(nom = "ADMIN")
        val roleClient = Role(nom = "CLIENT")

        roleDAO.saveAll(listOf(roleAdmin, roleClient))

        // === Utilisateurs ===
        val admin = Utilisateur(
            id = null,
            nom = "Super",
            prenom = "Admin",
            email = "admin@admin.com",
            mdp = passwordEncoder.encode("admin123"),
            role = roleAdmin
        )

        val client = Utilisateur(
            id = null,
            nom = "Jean",
            prenom = "Client",
            email = "client@client.com",
            mdp = passwordEncoder.encode("client123"),
            role = roleClient
        )

        utilisateurDAO.saveAll(listOf(admin, client))
    }
}