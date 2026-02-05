Week 4 ToDo App – Jetpack Compose Navigation

Navigointi Jetpack Composessa

Navigointi Jetpack Composessa tarkoittaa sovelluksen eri näkymien (“screenien”) välillä liikkumista käyttäen NavControlleria ja NavHostia.
NavController hallitsee navigointia, eli pitää kirjaa nykyisestä ruudusta ja mahdollistaa siirtymisen eri reitteihin.
NavHost kartoittaa reitit (composable(route = "home")) ja näyttää oikean Composable-näkymän navigoinnin perusteella.

Sovelluksen navigaatiorakenne

Sovellus sisältää kaksi pääruutua:
HomeScreen – tehtävälista
CalendarScreen – tehtävät ryhmiteltynä päivämäärän mukaan

Navigointi toteutetaan siten, että yläpalkin painikkeet lähettävät callbackin MainActivitylle, joka kutsuu navController.navigate(...).
Home → Calendar: käyttäjä painaa kalenteri-ikonia HomeScreenillä → NavController näyttää CalendarScreenin
Calendar → Home: käyttäjä painaa takaisin/lista-ikonia → NavController näyttää HomeScreenin
AddTask ja editTask eivät käytä navigointia, vaan avautuvat AlertDialogilla samassa ruudussa.

Arkkitehtuuri – MVVM + Navigointi

Sovelluksessa on yksi TaskViewModel, joka hallitsee kaikkia tehtäviä ja dialogien tilaa.
Molemmat ruudut (HomeScreen ja CalendarScreen) käyttävät samaa ViewModelia.
Näin navigoinnin yli tila säilyy ja molemmat screenit päivittyvät, kun tehtäviä lisätään, muokataan tai merkitään tehdyiksi.
Dialogit (addTask ja editTask) käyttävät ViewModelin tilaa selectedTask ja showAddDialog ilman erillistä navigointia.

CalendarScreen

Tehtävät ryhmitellään päivämäärän (dueDate) mukaan käyttäen groupBy.
Näytetään LazyColumnissa, jossa jokaisen päivän tehtävät näkyvät omassa ryhmässään otsikon alla.
Käyttäjä voi klikata tehtävää avataksesi DetailDialog muokkausta varten.
Checkboxien tila (done) päivittyy suoraan ViewModeliin, jolloin suodatus “Done/Not done” toimii oikein.

AlertDialog – addTask ja editTask

addTask: Näyttää tekstikentät otsikolle ja kuvaukselle. “Add” lisää uuden tehtävän ViewModeliin, “Cancel” sulkee dialogin.
editTask (DetailDialog): Esitäytetyt kentät valitun tehtävän tiedoilla.
“Save” päivittää tehtävän ViewModeliin
“Delete” poistaa tehtävän
“Cancel” sulkee dialogin ilman muutoksia
