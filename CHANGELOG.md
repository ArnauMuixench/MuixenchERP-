# Changelog

Totes les modificacions importants del projecte són documentades aquí

Aquest projecte segueix Semantic Versioning (SemVer)

# [v1.3.0] - 2026/11/04
## Afegit/Millorat
- Creació d'una API REST, per a fer el salt a la versió web/navegador i a la versió per a dispositius mòbils.
- Creació de la primera versió web, emprant els llenguatges html, css i javascript en el nou fitxer index.html.
- Implementació oficial del sistema de càlcul de divises, emprant les APIs externes de FreeCurrencyAPI i ExchangeRate API.
- Implementació d'una nova taula a la BBDD que emmagatzema el valor més recent de cada divisa, fent servir l'Euro com a divisa base. També s'ha creat la classe entitat, el repositori corresponent, els DTOs i la classe servei.
- Implementació del sistema automàtic d'actualització de divises, que consisteix que cada 4 hores, consulta amb les APIs per a registrar els nous valors.
- Inclusió oficial del ServeiBenefici, que registra la base imposable, les comissions aplicades, el benefici brut, els impostos pagats i el benefici net. Tot això, el sistema ho calcula de manera automàtica segons les dades d'IVA dels països registrats i el percentatge de comissió de UpWork.
- S'han afegit noves divises. Ara, el catàleg compta amb la Lliura esterlina, el Ien japonès, el Franc suís, el dòlar canadenc, el Pes argentí, el Pes colombià, el Dinar kuwaití, la Corona noruega, la Corona sueca, la Corona danesa, la Corona txeca, la Corona islandesa, el Balboa panameny, el Lev búlgar, el Flòrint hongarès, el Leu romanès, el Zloty polonès, el Dinar serbi i el Lek albanès.
- S'han inclòs nous països. Ara, estan disponibles tots els països d'Europa, d'Amèrica estan disponibles l'Equador, El Salvador, Panamà, Canadà, Argentina i Colòmbia, a més dels ja registrats Estats Units i Mèxic, el Japó i Kuwait.
- Amb l'addició dels països, s'ha inclòs el percentatge d'IVA o similar que es cobra per país, per al funcionament del ServeiBenefici i permetre els càlculs automàtics dels beneficis.
- Amb l'addició de les noves divises i països, s'han canviat el tipus de dada de les files enums de la base de dades, passant a ser totes Varchar. La de la plataforma, també ha passat a ser-ho perquè s'inclouran noves plataformes de freelancing en un futur, amb el seu respectiu funcionament.
- Implementació d'una millora estètica al panell d'estadístiques, que consisteix en que a mesura es van treballant amb diferents divises, en diferents plataformes o amb clients de diferents països, es van afegint al panell amb la seva respectiva targeta estadística, fent que el panell sigui més dinàmic i còmode.
- Addició dels camps financers corresponents a la taula Clients de la base de dades, així com els atributs a la classe entitat.
- Amb l'entrada en funcionament del Servei Benefici, s'ha inclòs una nova interfície, que fent clic dret sobre una comanda, es pot veure el detall financer.

## Canviat
- Modificacions en els diferents camps de la taula Clients de la base de dades. S'han modificat els tipus de camps del país, plataforma i la resta d'enums, que han passat a ser de tipus Varchar.
- Addició dels camps financers de la base imposable, el benefici brut, les comissions, l'iva i el benefici net amb l'entrada en funcionament del ServeiBenefici.
- Eliminació oficial dels valors hardcoded de les divises amb la implementació del nou sistema de càlcul de divises.
- En el camp del preu a la taula de les comandes dels clients, ara es reflecteix el benefici net de cada comanda, amb l'entrada en funcionament del Servei Benefici. 

## Corregit
- Correcció de bugs visuals en la pestanya de recordatoris, en la que els textos estaven desalineats.
- Millora del comportament del ratolí i dels elements seleccionats, permetent desseleccionar-los fent clic en qualsevol lloc de l'inteerfície. Això, millora la comoditat a l'hora de fer servir l'ERP.
- 

______________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

# [v1.2.1] - 2026/09/13
## Afegit/Millorat
- Implementació d'un apartat de configuració per a modificar les dades bàsiques de l'usuari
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