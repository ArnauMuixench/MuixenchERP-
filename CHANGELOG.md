# Changelog

Totes les modificacions importants del projecte són documentades aquí

Aquest projecte segueix Semantic Versioning (SemVer)

# [v1.3.0] - En desenvolupament
## Afegit/Millorat
- 

## Canviat
- 

## Corregit
- 

______________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

# [v1.2.1] - 2026/09/13
## Afegit/Millorat
- Implementació d'un apartat a configuració per a modificar les dades bàsiques de l'usuari
- Implementació definitiva d'un servei de correu automàtic per a enviar tokens i millorar així, la seguretat del sistema d'usuaris de l'aplicació.
- Amb la implemetació del servei de correu i de l'apartat per a modificar les dades, s'han afegit uns tokens extra per a confirmar canvis de correu i per a recuperar la contrassenya.
- Implementació de mètodes per exportar les dades dels clients a fitxers JSON, CSV, Excel i PDF. Es poden exportar totes i també, es poden seleccionar quines es volen exportar. 
- Implementació de Flyway, permetent consultes més ràpides i directes amb la BBDD. 
- Implementació de l'excepció TokenInvalid, amb la implementació del ServeiCorreu. 

## Canviat
- Canvi en el gestor de la base de dades. En aquesta versió, s'ha passat del gestor XAMPP al MySQL Workbench. 
- Amb la implementació de servei de correu, la finestra de verificació deixa de contenir el token, ja que aquest s'envia via correu.
- Substitució del fitxer application.properties per l'application.yml. 
- Supressió de la classe CartaDashboard. Ara, el PanellDashboard fa servir la classe TargetaUI. 
- Eliminació del preu per hora d'UpWork hardcoded. Ara, s'emmagatzema al nou fitxer application.yml, junt amb les propietats de l'aplicació.
- Canvi a la interfície de la taula dels clients. S'han eliminat les columnes que emmagatzemaven el preu en les diferents divises i ara es mostren al camp 'preu' amb la divisa usada.
- Eliminació del camp preu total hores. Ara està fusionat amb el camp del preu, i si és per hores, es mostraran al costat a la columna del nombre d'hores. 
- Eliminació de DialegsUI. Ara, tota la responsabilitat de mostrar els diàlegs d'error, confirmació, info i avís, passa a la classe Dialogs. 

## Corregit
- Corregit el bug visual de les icones. Ara, el fons blanc que tenien, ja no es veu i es mostren més integrades amb la interfície.
- Correció del bug que modificava el preu de les comandes ja registrades d'UpWork al modificar el preu per hora. 
- Corregit el bug que afegia a dins de la pestanya de recordatoris totes les comandes pendents que no son urgents. 

______________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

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