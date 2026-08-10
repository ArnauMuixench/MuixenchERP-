# Changelog

Totes les modificacions importants del projecte són documentades aquí

Aquest projecte segueix Semantic Versioning (SemVer)

# [v1.2.0] - 2026/08/10
## Afegit/Millorat
- Implementació de filtres avançats de cerca, en substitució de la barra de cerca que hi havia fins ara.
- Desenvolupament d'una API interna per a separar la lògica de la GUI.
- Incorporació d'un dashboard per a seguir l'actualitat del negoci.
- Incorporació de pestanyes al panell principal per organitzar el dashboard, la gestió de clients, el panell d'estadístiques i el panell de recordatoris.
- Incorporació d'informació sobre les entregues del dia, de la setmana les propres entregues i les comandes endarrerides al dashboard.
- Incorporació del recompte de recordatoris pendents a la pestanya de recordatoris.
- Millora de la distribució i centralització dels formularis de les finestres de login, registre i verificació.
- Millora de l'organització i reutilització dels components gràfics mitjançant APIs internes de la interfície.

## Canviat
- Implementació massiva de la nova API interna a les diferents classes de la GUI.
- Redisseny del panell principal amb la incorporació d'un sistema de pestanyes.
- Migració dels panells d'estadístiques i de recordatoris al sistema de pestanyes.
- Eliminació dels botons d'accés directe a les estadístiques i els recordatoris, ja que aquests ja disposen d'una pestanya pròpia.
- Millora de la distribució dels camps i botons dels formularis per aconseguir una interfície més compacta i centrada.

## Corregit
- Corregit el bug del preu total per hores, que mostrava el valor a 0.
- Corregit el bug de la duplicació de registres a l'hora de modificar dades ja existents.
- Corregit el bug que permetia als usuaris no administradors gestionar els usuaris existents.
- Corregit el bug que no controlava correctament l'estat de la comanda en cas d'incloure's una data d'entrega final, l'estat de la comanda passa automàticament a entregat.
- Corregit el recompte de les comandes endarrerides, que ara inclou tant les comandes pendents amb la data d'entrega prevista  superada com les comandes entregades fora de termini.
- Corregits diversos probleme de distribució i dimensions dels camps dels formularis de login, registre i verificació.

______________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

# [v1.1.1] - 2026/07/31
## Corregit
- Corregit el mètode 'existsByCorreuElectronic' i 'existsByNomUsuari' del repositori d'usuaris.

______________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

# [v1.1.0] - 2026/07/31
## Canviat
- Migració completa d'Hibernate a Spring Data JPA.
- Nova arquitectura basada en repositoris en substitució dels DAO's.
- Reorganització de paquets.
- Eliminació d'HibernateUtil.
- Refactorització dels serveis.
- Optimització de la GUI.

## Afegit
- Repositoris 'ClientRepository' i 'UsuariRepository'.
- Nous paquets per a gestionar la GUI.

______________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

# [v1.0.0] - 2026/07/14
## Primera versió estable

- Ús d'Hibernate per a gestionar la base de dades
- Gestió de clients.
- Gestió d'usuaris.
- Inici de sessió, registre i verificació.
- Estadístiques.