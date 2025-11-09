package com.example.juegosdemesa.features.trivia.data

import com.example.juegosdemesa.features.trivia.model.TriviaQuestion
import kotlin.random.Random

class TriviaRepository {

    fun getQuestions(): List<TriviaQuestion> {
        val preguntas = listOf(
            // 🌎 Cultura general
            TriviaQuestion(
                id = "1",
                category = "Cultura general",
                question = "¿Cuál es el idioma oficial de Brasil?",
                answers = listOf("Portugués", "Español", "Inglés", "Francés"),
                correctIndex = 0,
                hint = "No es el mismo idioma que se habla en la mayoría de Sudamérica."
            ),
            TriviaQuestion(
                id = "2",
                category = "Cultura general",
                question = "¿En qué continente se encuentra Egipto?",
                answers = listOf("Asia", "África", "Europa", "Oceanía"),
                correctIndex = 1,
                hint = "Está junto al río Nilo."
            ),
            TriviaQuestion(
                id = "3",
                category = "Cultura general",
                question = "¿Cuál es la moneda oficial de México?",
                answers = listOf("Peso mexicano", "Dólar", "Real", "Bolívar"),
                correctIndex = 0,
                hint = "Tiene el mismo nombre que la moneda argentina."
            ),
            TriviaQuestion(
                id = "4",
                category = "Cultura general",
                question = "¿Cuál es el país más grande de Sudamérica?",
                answers = listOf("Argentina", "Colombia", "Brasil", "Perú"),
                correctIndex = 2,
                hint = "Su capital es Brasilia."
            ),
            TriviaQuestion(
                id = "5",
                category = "Cultura general",
                question = "¿Qué animal es conocido como el rey de la selva?",
                answers = listOf("Tigre", "León", "Jaguar", "Elefante"),
                correctIndex = 1,
                hint = "Aparece en 'El Rey León'."
            ),

            // ⚽ Fútbol
            TriviaQuestion(
                id = "6",
                category = "Fútbol",
                question = "¿Qué selección ganó el Mundial de Qatar 2022?",
                answers = listOf("Argentina", "Francia", "Brasil", "Croacia"),
                correctIndex = 0,
                hint = "Su capitán fue Lionel Messi."
            ),
            TriviaQuestion(
                id = "7",
                category = "Fútbol",
                question = "¿Cuántos jugadores tiene un equipo de fútbol en la cancha?",
                answers = listOf("10", "11", "12", "9"),
                correctIndex = 1,
                hint = "Incluye al arquero."
            ),
            TriviaQuestion(
                id = "8",
                category = "Fútbol",
                question = "¿En qué país nació Diego Maradona?",
                answers = listOf("Uruguay", "Argentina", "España", "Chile"),
                correctIndex = 1,
                hint = "Su apodo era 'El Pelusa'."
            ),
            TriviaQuestion(
                id = "9",
                category = "Fútbol",
                question = "¿Qué país ganó más Copas del Mundo de fútbol?",
                answers = listOf("Alemania", "Italia", "Brasil", "Francia"),
                correctIndex = 2,
                hint = "Tiene 5 títulos mundiales."
            ),
            TriviaQuestion(
                id = "10",
                category = "Fútbol",
                question = "¿Qué jugador argentino es conocido como 'La Pulga'?",
                answers = listOf("Di María", "Messi", "Agüero", "Riquelme"),
                correctIndex = 1,
                hint = "Jugó en el Barcelona y en el PSG."
            ),

            // 🎬 Cine
            TriviaQuestion(
                id = "11",
                category = "Cine",
                question = "¿Quién dirigió la película 'Titanic'?",
                answers = listOf("Steven Spielberg", "James Cameron", "Christopher Nolan", "Peter Jackson"),
                correctIndex = 1,
                hint = "También dirigió 'Avatar'."
            ),
            TriviaQuestion(
                id = "12",
                category = "Cine",
                question = "¿Cómo se llama el payaso en la película 'Eso'?",
                answers = listOf("Pennywise", "Joker", "Ronald", "Krusto"),
                correctIndex = 0,
                hint = "Vive en las alcantarillas de Derry."
            ),
            TriviaQuestion(
                id = "13",
                category = "Cine",
                question = "¿Qué actor interpreta a Jack Sparrow en 'Piratas del Caribe'?",
                answers = listOf("Orlando Bloom", "Johnny Depp", "Brad Pitt", "Tom Cruise"),
                correctIndex = 1,
                hint = "También actuó en 'Eduardo Manostijeras'."
            ),
            TriviaQuestion(
                id = "14",
                category = "Cine",
                question = "¿Cómo se llama la película donde los juguetes cobran vida?",
                answers = listOf("Toy Story", "Cars", "Intensamente", "Monsters Inc."),
                correctIndex = 0,
                hint = "El protagonista se llama Woody."
            ),
            TriviaQuestion(
                id = "15",
                category = "Cine",
                question = "¿Qué película ganó el Óscar a Mejor Película en 2023?",
                answers = listOf("Avatar 2", "Todo en todas partes al mismo tiempo", "Top Gun: Maverick", "Elvis"),
                correctIndex = 1,
                hint = "Su nombre tiene tres 'todo' en español."
            ),

            // 📖 Biblia
            TriviaQuestion(
                id = "16",
                category = "Biblia",
                question = "¿Quién construyó el arca para salvar a los animales del diluvio?",
                answers = listOf("Abraham", "Moisés", "Noé", "David"),
                correctIndex = 2,
                hint = "Dios le ordenó hacerlo con madera de gofer."
            ),
            TriviaQuestion(
                id = "17",
                category = "Biblia",
                question = "¿Quién fue tragado por un gran pez según la Biblia?",
                answers = listOf("Jonás", "Pedro", "Daniel", "Elías"),
                correctIndex = 0,
                hint = "Dios lo envió a predicar a Nínive."
            ),
            TriviaQuestion(
                id = "18",
                category = "Biblia",
                question = "¿Qué profeta abrió el mar Rojo?",
                answers = listOf("Moisés", "Elías", "Josué", "Samuel"),
                correctIndex = 0,
                hint = "Liberó al pueblo de Israel de Egipto."
            ),
            TriviaQuestion(
                id = "19",
                category = "Biblia",
                question = "¿Quién traicionó a Jesús por treinta monedas?",
                answers = listOf("Pedro", "Juan", "Judas Iscariote", "Tomás"),
                correctIndex = 2,
                hint = "Luego se arrepintió y se quitó la vida."
            ),
            TriviaQuestion(
                id = "20",
                category = "Biblia",
                question = "¿Dónde nació Jesús?",
                answers = listOf("Jerusalén", "Belén", "Nazaret", "Egipto"),
                correctIndex = 1,
                hint = "Sus padres viajaron allí por un censo."
            ),

            // 🎶 Música
            TriviaQuestion(
                id = "21",
                category = "Música",
                question = "¿Qué cantante argentino interpretó 'Color Esperanza'?",
                answers = listOf("Chayanne", "Diego Torres", "Ricky Martin", "Luis Fonsi"),
                correctIndex = 1,
                hint = "Es hijo del actor y cantante Lalo Torres."
            ),
            TriviaQuestion(
                id = "22",
                category = "Música",
                question = "¿De qué país es la cantante Shakira?",
                answers = listOf("Venezuela", "Colombia", "Puerto Rico", "México"),
                correctIndex = 1,
                hint = "Es de Barranquilla."
            ),
            TriviaQuestion(
                id = "23",
                category = "Música",
                question = "¿Qué banda británica compuso 'Bohemian Rhapsody'?",
                answers = listOf("The Beatles", "Queen", "Rolling Stones", "Coldplay"),
                correctIndex = 1,
                hint = "Su vocalista fue Freddie Mercury."
            ),
            TriviaQuestion(
                id = "24",
                category = "Música",
                question = "¿Qué cantante mexicano es conocido como 'El Sol de México'?",
                answers = listOf("Luis Miguel", "Juan Gabriel", "Vicente Fernández", "Emmanuel"),
                correctIndex = 0,
                hint = "Interpretó 'La incondicional'."
            ),
            TriviaQuestion(
                id = "25",
                category = "Música",
                question = "¿Quién canta el tema 'Despacito' junto a Daddy Yankee?",
                answers = listOf("Luis Fonsi", "Maluma", "Bad Bunny", "J Balvin"),
                correctIndex = 0,
                hint = "Es puertorriqueño y comenzó con baladas."
            ),

            // 🌌 Ciencia / Universo
            TriviaQuestion(
                id = "26",
                category = "Ciencia",
                question = "¿Qué gas respiramos principalmente los seres humanos?",
                answers = listOf("Dióxido de carbono", "Oxígeno", "Nitrógeno", "Helio"),
                correctIndex = 1,
                hint = "Representa el 21% del aire."
            ),
            TriviaQuestion(
                id = "27",
                category = "Ciencia",
                question = "¿Cuál es el planeta más cercano al Sol?",
                answers = listOf("Venus", "Tierra", "Mercurio", "Marte"),
                correctIndex = 2,
                hint = "También es el más pequeño del sistema solar."
            ),
            TriviaQuestion(
                id = "28",
                category = "Ciencia",
                question = "¿Qué órgano del cuerpo humano bombea la sangre?",
                answers = listOf("Cerebro", "Pulmones", "Corazón", "Hígado"),
                correctIndex = 2,
                hint = "Late sin descanso."
            ),
            TriviaQuestion(
                id = "29",
                category = "Ciencia",
                question = "¿Qué instrumento se usa para observar las estrellas?",
                answers = listOf("Microscopio", "Telescopio", "Periscopio", "Estetoscopio"),
                correctIndex = 1,
                hint = "Se usa en observatorios astronómicos."
            ),
            TriviaQuestion(
                id = "30",
                category = "Ciencia",
                question = "¿Cuál es el elemento químico representado por 'H'?",
                answers = listOf("Helio", "Hidrógeno", "Hierro", "Hafnio"),
                correctIndex = 1,
                hint = "Es el más liviano y forma el agua."
            ),
            // 🧠 Historia
            TriviaQuestion(
                id = "31",
                category = "Historia",
                question = "¿En qué año terminó la Segunda Guerra Mundial?",
                answers = listOf("1939", "1945", "1950", "1942"),
                correctIndex = 1,
                hint = "Ese mismo año se lanzaron las bombas sobre Hiroshima y Nagasaki."
            ),
            TriviaQuestion(
                id = "32",
                category = "Historia",
                question = "¿Quién fue el primer emperador del Imperio Romano?",
                answers = listOf("Nerón", "César Augusto", "Julio César", "Tiberio"),
                correctIndex = 1,
                hint = "Fue el sucesor adoptivo de Julio César."
            ),
            TriviaQuestion(
                id = "33",
                category = "Historia",
                question = "¿Qué civilización construyó Machu Picchu?",
                answers = listOf("Maya", "Azteca", "Inca", "Tolteca"),
                correctIndex = 2,
                hint = "Su capital era Cuzco."
            ),
            TriviaQuestion(
                id = "34",
                category = "Historia",
                question = "¿Quién fue el libertador de cinco países de Sudamérica?",
                answers = listOf("San Martín", "Bolívar", "Artigas", "Sucre"),
                correctIndex = 1,
                hint = "Su nombre completo era Simón Antonio de la Santísima Trinidad."
            ),
            TriviaQuestion(
                id = "35",
                category = "Historia",
                question = "¿Qué barco se hundió en su primer viaje en 1912?",
                answers = listOf("Titanic", "Lusitania", "Britannic", "Queen Mary"),
                correctIndex = 0,
                hint = "Fue llamado 'el barco insumergible'."
            ),

            // 🌌 Universo
            TriviaQuestion(
                id = "36",
                category = "Universo",
                question = "¿Cómo se llama nuestra galaxia?",
                answers = listOf("Vía Láctea", "Andrómeda", "Sagitario A", "Centauro"),
                correctIndex = 0,
                hint = "Debe su nombre a una sustancia blanca y dulce."
            ),
            TriviaQuestion(
                id = "37",
                category = "Universo",
                question = "¿Qué planeta tiene los anillos más visibles?",
                answers = listOf("Urano", "Saturno", "Neptuno", "Júpiter"),
                correctIndex = 1,
                hint = "Sus anillos están hechos de hielo y polvo."
            ),
            TriviaQuestion(
                id = "38",
                category = "Universo",
                question = "¿Qué estrella es el centro del sistema solar?",
                answers = listOf("La Tierra", "El Sol", "Polaris", "Sirius"),
                correctIndex = 1,
                hint = "Es una estrella de tipo G."
            ),
            TriviaQuestion(
                id = "39",
                category = "Universo",
                question = "¿Cómo se llama el satélite natural de la Tierra?",
                answers = listOf("Luna", "Io", "Europa", "Titán"),
                correctIndex = 0,
                hint = "Controla las mareas."
            ),
            TriviaQuestion(
                id = "40",
                category = "Universo",
                question = "¿Cuál es el planeta más grande del sistema solar?",
                answers = listOf("Júpiter", "Saturno", "Neptuno", "Urano"),
                correctIndex = 0,
                hint = "Su gran mancha roja es una tormenta gigante."
            ),

            // 🏛️ Arte y literatura
            TriviaQuestion(
                id = "41",
                category = "Arte",
                question = "¿Quién pintó el famoso mural 'Guernica'?",
                answers = listOf("Salvador Dalí", "Pablo Picasso", "Joan Miró", "Diego Rivera"),
                correctIndex = 1,
                hint = "Era español y uno de los fundadores del cubismo."
            ),
            TriviaQuestion(
                id = "42",
                category = "Literatura",
                question = "¿Quién escribió 'Cien años de soledad'?",
                answers = listOf("Mario Vargas Llosa", "Julio Cortázar", "Gabriel García Márquez", "Isabel Allende"),
                correctIndex = 2,
                hint = "Ganó el Nobel de Literatura en 1982."
            ),
            TriviaQuestion(
                id = "43",
                category = "Literatura",
                question = "¿Cuál es la obra más famosa de Miguel de Cervantes?",
                answers = listOf("Don Quijote de la Mancha", "La Celestina", "El Lazarillo de Tormes", "Fuenteovejuna"),
                correctIndex = 0,
                hint = "Su protagonista luchaba contra molinos de viento."
            ),
            TriviaQuestion(
                id = "44",
                category = "Arte",
                question = "¿Qué pintor neerlandés se cortó una oreja?",
                answers = listOf("Monet", "Van Gogh", "Renoir", "Rembrandt"),
                correctIndex = 1,
                hint = "Pintó 'La noche estrellada'."
            ),
            TriviaQuestion(
                id = "45",
                category = "Literatura",
                question = "¿Qué poeta chileno escribió 'Veinte poemas de amor y una canción desesperada'?",
                answers = listOf("Pablo Neruda", "Gabriela Mistral", "Benedetti", "Borges"),
                correctIndex = 0,
                hint = "Su verdadero nombre era Ricardo Eliécer Neftalí Reyes."
            ),

            // 💡 Ciencia y naturaleza
            TriviaQuestion(
                id = "46",
                category = "Ciencia",
                question = "¿Qué planeta es conocido por tener una gran mancha roja?",
                answers = listOf("Marte", "Júpiter", "Neptuno", "Saturno"),
                correctIndex = 1,
                hint = "Esa mancha es una tormenta que dura siglos."
            ),
            TriviaQuestion(
                id = "47",
                category = "Ciencia",
                question = "¿Cuál es el metal más liviano?",
                answers = listOf("Oro", "Hierro", "Litio", "Plata"),
                correctIndex = 2,
                hint = "Se usa en las baterías de celulares."
            ),
            TriviaQuestion(
                id = "48",
                category = "Ciencia",
                question = "¿Qué animal pone los huevos más grandes?",
                answers = listOf("Ballena", "Avestruz", "Cocodrilo", "Águila"),
                correctIndex = 1,
                hint = "Es el ave más grande que existe."
            ),
            TriviaQuestion(
                id = "49",
                category = "Ciencia",
                question = "¿Qué científico propuso la teoría de la relatividad?",
                answers = listOf("Newton", "Einstein", "Galileo", "Copérnico"),
                correctIndex = 1,
                hint = "Su famosa ecuación es E=mc²."
            ),
            TriviaQuestion(
                id = "50",
                category = "Ciencia",
                question = "¿Qué fenómeno natural mide la escala de Richter?",
                answers = listOf("Huracanes", "Terremotos", "Tornados", "Volcanes"),
                correctIndex = 1,
                hint = "Se produce por el movimiento de las placas tectónicas."
            ),

            // 💃 Cultura pop / entretenimiento
            TriviaQuestion(
                id = "51",
                category = "Cultura Pop",
                question = "¿Qué superhéroe tiene como identidad secreta a Bruce Wayne?",
                answers = listOf("Superman", "Batman", "Iron Man", "Spiderman"),
                correctIndex = 1,
                hint = "Vive en Ciudad Gótica."
            ),
            TriviaQuestion(
                id = "52",
                category = "Cultura Pop",
                question = "¿En qué serie aparece el personaje 'Walter White'?",
                answers = listOf("Breaking Bad", "The Walking Dead", "Better Call Saul", "Narcos"),
                correctIndex = 0,
                hint = "Es un profesor de química que fabrica metanfetamina."
            ),
            TriviaQuestion(
                id = "53",
                category = "Cultura Pop",
                question = "¿Qué cantante es conocida como 'La Reina del Pop'?",
                answers = listOf("Britney Spears", "Madonna", "Lady Gaga", "Beyoncé"),
                correctIndex = 1,
                hint = "Saltó a la fama en los años 80."
            ),
            TriviaQuestion(
                id = "54",
                category = "Cultura Pop",
                question = "¿Cómo se llama el parque temático de Disney en Florida?",
                answers = listOf("Magic Kingdom", "Disneyland París", "Universal Studios", "Epcot"),
                correctIndex = 0,
                hint = "Tiene un castillo de Cenicienta."
            ),
            TriviaQuestion(
                id = "55",
                category = "Cultura Pop",
                question = "¿Qué videojuego popular presenta un mundo de cubos?",
                answers = listOf("Minecraft", "Fortnite", "Roblox", "Among Us"),
                correctIndex = 0,
                hint = "Su nombre combina 'mina' y 'construcción'."
            ),

            // ⚕️ Cuerpo humano
            TriviaQuestion(
                id = "56",
                category = "Cuerpo humano",
                question = "¿Cuántos huesos tiene el cuerpo humano adulto?",
                answers = listOf("206", "210", "199", "180"),
                correctIndex = 0,
                hint = "Supera los 200."
            ),
            TriviaQuestion(
                id = "57",
                category = "Cuerpo humano",
                question = "¿Cuál es el órgano más grande del cuerpo humano?",
                answers = listOf("El corazón", "La piel", "El hígado", "El cerebro"),
                correctIndex = 1,
                hint = "Nos protege del exterior."
            ),
            TriviaQuestion(
                id = "58",
                category = "Cuerpo humano",
                question = "¿Dónde se encuentra el fémur?",
                answers = listOf("Brazo", "Pierna", "Cabeza", "Tórax"),
                correctIndex = 1,
                hint = "Es el hueso más largo del cuerpo."
            ),
            TriviaQuestion(
                id = "59",
                category = "Cuerpo humano",
                question = "¿Qué tipo de sangre es conocido como donante universal?",
                answers = listOf("O-", "O+", "AB+", "A+"),
                correctIndex = 0,
                hint = "Carece de antígenos A y B."
            ),
            TriviaQuestion(
                id = "60",
                category = "Cuerpo humano",
                question = "¿Qué órgano produce la insulina?",
                answers = listOf("Hígado", "Páncreas", "Riñón", "Estómago"),
                correctIndex = 1,
                hint = "Se encuentra detrás del estómago."
            ),
            // ⚽ Fútbol
            TriviaQuestion(
                id = "101",
                category = "Fútbol",
                question = "¿Qué país ganó el Mundial de la FIFA en 2022?",
                answers = listOf("Francia", "Argentina", "Brasil", "Croacia"),
                correctIndex = 1,
                hint = "Su capitán fue Lionel Messi."
            ),
            TriviaQuestion(
                id = "102",
                category = "Fútbol",
                question = "¿En qué club jugó Diego Maradona en Italia?",
                answers = listOf("Napoli", "Juventus", "Roma", "Inter de Milán"),
                correctIndex = 0,
                hint = "Ganó el Scudetto con un club del sur italiano."
            ),
            TriviaQuestion(
                id = "103",
                category = "Fútbol",
                question = "¿Qué jugador es conocido como 'O Rei' del fútbol?",
                answers = listOf("Pelé", "Ronaldo", "Ronaldinho", "Neymar"),
                correctIndex = 0,
                hint = "Ganó tres Copas del Mundo."
            ),
            TriviaQuestion(
                id = "104",
                category = "Fútbol",
                question = "¿Qué país fue sede del Mundial 2014?",
                answers = listOf("Brasil", "Sudáfrica", "Alemania", "Rusia"),
                correctIndex = 0,
                hint = "El torneo terminó con el famoso 7-1 contra Alemania."
            ),
            TriviaQuestion(
                id = "105",
                category = "Fútbol",
                question = "¿Cuál es el equipo con más Copas Libertadores ganadas?",
                answers = listOf("Boca Juniors", "Independiente", "River Plate", "Peñarol"),
                correctIndex = 1,
                hint = "Es conocido como el 'Rey de Copas'."
            ),

            // 📖 Biblia
            TriviaQuestion(
                id = "106",
                category = "Biblia",
                question = "¿Quién fue tragado por un gran pez o ballena?",
                answers = listOf("Jonás", "Moisés", "Elías", "Abraham"),
                correctIndex = 0,
                hint = "Ocurrió cuando huía de Dios rumbo a Nínive."
            ),
            TriviaQuestion(
                id = "107",
                category = "Biblia",
                question = "¿En qué ciudad nació Jesús?",
                answers = listOf("Belén", "Jerusalén", "Nazaret", "Egipto"),
                correctIndex = 0,
                hint = "Era conocida como la Ciudad de David."
            ),
            TriviaQuestion(
                id = "108",
                category = "Biblia",
                question = "¿Quién abrió el mar Rojo?",
                answers = listOf("Moisés", "Abraham", "Noé", "Elías"),
                correctIndex = 0,
                hint = "Guió al pueblo de Israel fuera de Egipto."
            ),
            TriviaQuestion(
                id = "109",
                category = "Biblia",
                question = "¿Qué apóstol negó tres veces a Jesús?",
                answers = listOf("Pedro", "Juan", "Andrés", "Santiago"),
                correctIndex = 0,
                hint = "El gallo cantó después de su negación."
            ),
            TriviaQuestion(
                id = "110",
                category = "Biblia",
                question = "¿Cuántos mandamientos entregó Dios a Moisés?",
                answers = listOf("10", "7", "12", "8"),
                correctIndex = 0,
                hint = "Fueron grabados en tablas de piedra."
            ),

            // 🎬 Cine
            TriviaQuestion(
                id = "111",
                category = "Cine",
                question = "¿Qué película ganó el Oscar a Mejor Película en 1998?",
                answers = listOf("Titanic", "El Paciente Inglés", "Forrest Gump", "Gladiador"),
                correctIndex = 0,
                hint = "Protagonizada por Leonardo DiCaprio y Kate Winslet."
            ),
            TriviaQuestion(
                id = "112",
                category = "Cine",
                question = "¿Quién interpreta a Jack Sparrow en 'Piratas del Caribe'?",
                answers = listOf("Johnny Depp", "Orlando Bloom", "Hugh Jackman", "Tom Cruise"),
                correctIndex = 0,
                hint = "También protagonizó 'Charlie y la fábrica de chocolate'."
            ),
            TriviaQuestion(
                id = "113",
                category = "Cine",
                question = "¿Qué película animada tiene como protagonista a un león llamado Simba?",
                answers = listOf("El Rey León", "Madagascar", "Zootopia", "Tarzán"),
                correctIndex = 0,
                hint = "Su banda sonora incluye 'Hakuna Matata'."
            ),
            TriviaQuestion(
                id = "114",
                category = "Cine",
                question = "¿Qué saga cinematográfica tiene un anillo como elemento central?",
                answers = listOf("Harry Potter", "El Señor de los Anillos", "Crónicas de Narnia", "Juego de Tronos"),
                correctIndex = 1,
                hint = "El anillo debe ser destruido en Mordor."
            ),
            TriviaQuestion(
                id = "115",
                category = "Cine",
                question = "¿En qué país se filmó gran parte de 'El Señor de los Anillos'?",
                answers = listOf("Nueva Zelanda", "Australia", "Irlanda", "Canadá"),
                correctIndex = 0,
                hint = "Famosa por sus paisajes verdes y montañosos."
            ),

            // 🎵 Música
            TriviaQuestion(
                id = "116",
                category = "Música",
                question = "¿Qué cantante argentino es conocido por la canción 'De música ligera'?",
                answers = listOf("Gustavo Cerati", "Charly García", "Fito Páez", "Andrés Calamaro"),
                correctIndex = 0,
                hint = "Fue líder de Soda Stereo."
            ),
            TriviaQuestion(
                id = "117",
                category = "Música",
                question = "¿Qué grupo interpretó la canción 'Bohemian Rhapsody'?",
                answers = listOf("Queen", "The Beatles", "Pink Floyd", "Rolling Stones"),
                correctIndex = 0,
                hint = "Su vocalista fue Freddie Mercury."
            ),
            TriviaQuestion(
                id = "118",
                category = "Música",
                question = "¿Qué cantante colombiana es conocida por su tema 'Waka Waka'?",
                answers = listOf("Karol G", "Shakira", "Greeicy", "Sofía Reyes"),
                correctIndex = 1,
                hint = "También interpreta 'La Tortura' junto a Alejandro Sanz."
            ),
            TriviaQuestion(
                id = "119",
                category = "Música",
                question = "¿Qué artista puertorriqueño lanzó el éxito 'Despacito'?",
                answers = listOf("Daddy Yankee", "Bad Bunny", "Luis Fonsi", "Ozuna"),
                correctIndex = 2,
                hint = "La canción fue un fenómeno global en 2017."
            ),
            TriviaQuestion(
                id = "120",
                category = "Música",
                question = "¿Qué cantante mexicana interpretó 'Amor eterno'?",
                answers = listOf("Rocío Dúrcal", "Ana Gabriel", "Yuridia", "Lupita D'Alessio"),
                correctIndex = 0,
                hint = "Fue una de las intérpretes favoritas de Juan Gabriel."
            ),

            // 🌎 Geografía
            TriviaQuestion(
                id = "121",
                category = "Geografía",
                question = "¿Cuál es la capital de Uruguay?",
                answers = listOf("Montevideo", "Asunción", "Buenos Aires", "Lima"),
                correctIndex = 0,
                hint = "Está ubicada a orillas del Río de la Plata."
            ),
            TriviaQuestion(
                id = "122",
                category = "Geografía",
                question = "¿Qué país tiene forma de una larga franja en Sudamérica?",
                answers = listOf("Chile", "Perú", "Argentina", "Ecuador"),
                correctIndex = 0,
                hint = "Se extiende desde el desierto de Atacama hasta la Antártida."
            ),
            TriviaQuestion(
                id = "123",
                category = "Geografía",
                question = "¿Cuál es el país más grande de Sudamérica?",
                answers = listOf("Brasil", "Argentina", "Colombia", "Perú"),
                correctIndex = 0,
                hint = "Su idioma oficial es el portugués."
            ),
            TriviaQuestion(
                id = "124",
                category = "Geografía",
                question = "¿Qué cordillera atraviesa casi toda Sudamérica?",
                answers = listOf("Los Andes", "Los Alpes", "El Himalaya", "El Cáucaso"),
                correctIndex = 0,
                hint = "Pasa por países como Chile, Perú y Colombia."
            ),
            TriviaQuestion(
                id = "125",
                category = "Geografía",
                question = "¿Cuál es la capital de México?",
                answers = listOf("Ciudad de México", "Guadalajara", "Monterrey", "Puebla"),
                correctIndex = 0,
                hint = "Es una de las ciudades más grandes del mundo."
            ),

            // 🧩 Cultura general
            TriviaQuestion(
                id = "126",
                category = "Cultura General",
                question = "¿Qué idioma se habla en Brasil?",
                answers = listOf("Portugués", "Español", "Inglés", "Francés"),
                correctIndex = 0,
                hint = "Es el único país de Sudamérica con ese idioma oficial."
            ),
            TriviaQuestion(
                id = "127",
                category = "Cultura General",
                question = "¿Qué país es famoso por el tango?",
                answers = listOf("Argentina", "España", "Uruguay", "Italia"),
                correctIndex = 0,
                hint = "Su capital es Buenos Aires."
            ),
            TriviaQuestion(
                id = "128",
                category = "Cultura General",
                question = "¿Cuál es la moneda oficial de la Unión Europea?",
                answers = listOf("Euro", "Libra", "Franco", "Dólar"),
                correctIndex = 0,
                hint = "Fue introducida en 2002."
            ),
            TriviaQuestion(
                id = "129",
                category = "Cultura General",
                question = "¿Qué famoso científico formuló las leyes del movimiento?",
                answers = listOf("Isaac Newton", "Einstein", "Tesla", "Galileo"),
                correctIndex = 0,
                hint = "Una manzana inspiró su teoría."
            ),
            TriviaQuestion(
                id = "130",
                category = "Cultura General",
                question = "¿Cuál es el océano más grande del mundo?",
                answers = listOf("Pacífico", "Atlántico", "Índico", "Ártico"),
                correctIndex = 0,
                hint = "Cubre más de un tercio de la Tierra."
            ),
            // 🔭 Ciencia y Universo
            TriviaQuestion(
                id = "201",
                category = "Ciencia",
                question = "¿Cuál es el planeta más grande del sistema solar?",
                answers = listOf("Saturno", "Júpiter", "Urano", "Neptuno"),
                correctIndex = 1,
                hint = "Es famoso por su gran mancha roja."
            ),
            TriviaQuestion(
                id = "202",
                category = "Ciencia",
                question = "¿Qué gas respiramos para vivir?",
                answers = listOf("Oxígeno", "Hidrógeno", "Nitrógeno", "Helio"),
                correctIndex = 0,
                hint = "Representa el 21% del aire que respiramos."
            ),
            TriviaQuestion(
                id = "203",
                category = "Ciencia",
                question = "¿Cuál es la velocidad de la luz en el vacío?",
                answers = listOf("300.000 km/s", "150.000 km/s", "1.000 km/s", "30.000 km/s"),
                correctIndex = 0,
                hint = "Aproximadamente trescientos mil kilómetros por segundo."
            ),
            TriviaQuestion(
                id = "204",
                category = "Ciencia",
                question = "¿Qué científico propuso la teoría de la relatividad?",
                answers = listOf("Albert Einstein", "Isaac Newton", "Stephen Hawking", "Galileo Galilei"),
                correctIndex = 0,
                hint = "Su famosa fórmula es E = mc²."
            ),
            TriviaQuestion(
                id = "205",
                category = "Ciencia",
                question = "¿Qué parte del cuerpo humano produce insulina?",
                answers = listOf("Páncreas", "Hígado", "Corazón", "Riñón"),
                correctIndex = 0,
                hint = "Es un órgano del sistema digestivo."
            ),

            // 🎬 Cine y series
            TriviaQuestion(
                id = "206",
                category = "Cine",
                question = "¿Quién interpreta a Iron Man en las películas de Marvel?",
                answers = listOf("Robert Downey Jr.", "Chris Evans", "Mark Ruffalo", "Tom Holland"),
                correctIndex = 0,
                hint = "También actuó en 'Sherlock Holmes'."
            ),
            TriviaQuestion(
                id = "207",
                category = "Cine",
                question = "¿Cómo se llama el planeta natal de Superman?",
                answers = listOf("Krypton", "Vulcano", "Tatooine", "Pandora"),
                correctIndex = 0,
                hint = "Fue destruido antes de que él llegara a la Tierra."
            ),
            TriviaQuestion(
                id = "208",
                category = "Cine",
                question = "¿Qué película popularizó la frase 'Que la fuerza te acompañe'?",
                answers = listOf("Star Wars", "Matrix", "Blade Runner", "Avatar"),
                correctIndex = 0,
                hint = "Apareció por primera vez en 1977."
            ),
            TriviaQuestion(
                id = "209",
                category = "Cine",
                question = "¿Qué actor interpretó al Guasón en 'El Caballero de la Noche'?",
                answers = listOf("Heath Ledger", "Joaquin Phoenix", "Jack Nicholson", "Jared Leto"),
                correctIndex = 0,
                hint = "Recibió un Oscar póstumo por ese papel."
            ),
            TriviaQuestion(
                id = "210",
                category = "Cine",
                question = "¿Qué película animada trata sobre un robot que limpia la Tierra?",
                answers = listOf("WALL·E", "Robots", "Big Hero 6", "Up"),
                correctIndex = 0,
                hint = "Su historia comienza en un planeta lleno de basura."
            ),

            // 🌎 Geografía
            TriviaQuestion(
                id = "211",
                category = "Geografía",
                question = "¿Cuál es el país más pequeño de Sudamérica?",
                answers = listOf("Surinam", "Uruguay", "Guayana", "Ecuador"),
                correctIndex = 0,
                hint = "Se habla neerlandés allí."
            ),
            TriviaQuestion(
                id = "212",
                category = "Geografía",
                question = "¿Cuál es la montaña más alta del mundo?",
                answers = listOf("K2", "Everest", "Aconcagua", "Makalu"),
                correctIndex = 1,
                hint = "Se encuentra en la cordillera del Himalaya."
            ),
            TriviaQuestion(
                id = "213",
                category = "Geografía",
                question = "¿Cuál es la capital de Canadá?",
                answers = listOf("Toronto", "Ottawa", "Montreal", "Vancouver"),
                correctIndex = 1,
                hint = "Está en la provincia de Ontario."
            ),
            TriviaQuestion(
                id = "214",
                category = "Geografía",
                question = "¿En qué continente se encuentra Egipto?",
                answers = listOf("África", "Asia", "Europa", "Oceanía"),
                correctIndex = 0,
                hint = "Aunque una parte del Sinaí pertenece a Asia."
            ),
            TriviaQuestion(
                id = "215",
                category = "Geografía",
                question = "¿Qué río atraviesa Egipto?",
                answers = listOf("Tigris", "Éufrates", "Nilo", "Amazonas"),
                correctIndex = 2,
                hint = "Es considerado el más largo del continente africano."
            ),

            // 📖 Biblia
            TriviaQuestion(
                id = "216",
                category = "Biblia",
                question = "¿Quién construyó el arca para salvar a los animales del diluvio?",
                answers = listOf("Noé", "Abraham", "Jacob", "Moisés"),
                correctIndex = 0,
                hint = "Obedeció a Dios construyendo una gran embarcación."
            ),
            TriviaQuestion(
                id = "217",
                category = "Biblia",
                question = "¿Cuál fue el primer milagro de Jesús?",
                answers = listOf("Convertir el agua en vino", "Caminar sobre el agua", "Multiplicar los panes", "Resucitar a Lázaro"),
                correctIndex = 0,
                hint = "Ocurrió durante una boda en Caná."
            ),
            TriviaQuestion(
                id = "218",
                category = "Biblia",
                question = "¿Quién fue el traidor que entregó a Jesús?",
                answers = listOf("Judas Iscariote", "Pedro", "Tomás", "Juan"),
                correctIndex = 0,
                hint = "Recibió 30 monedas de plata por hacerlo."
            ),
            TriviaQuestion(
                id = "219",
                category = "Biblia",
                question = "¿En qué mar Moisés separó las aguas?",
                answers = listOf("Mar Rojo", "Mar Muerto", "Mar Mediterráneo", "Mar de Galilea"),
                correctIndex = 0,
                hint = "Permitió que el pueblo de Israel cruzara en seco."
            ),
            TriviaQuestion(
                id = "220",
                category = "Biblia",
                question = "¿Quién mató al gigante Goliat?",
                answers = listOf("David", "Sansón", "Saúl", "Salomón"),
                correctIndex = 0,
                hint = "Usó una honda y una piedra."
            ),

            // 🎵 Música
            TriviaQuestion(
                id = "221",
                category = "Música",
                question = "¿Qué cantante es conocido como 'El Sol de México'?",
                answers = listOf("Luis Miguel", "Vicente Fernández", "Juan Gabriel", "José José"),
                correctIndex = 0,
                hint = "Comenzó su carrera siendo adolescente."
            ),
            TriviaQuestion(
                id = "222",
                category = "Música",
                question = "¿Cuál de estos artistas es colombiano?",
                answers = listOf("Maluma", "Ricky Martin", "Luis Fonsi", "Enrique Iglesias"),
                correctIndex = 0,
                hint = "Es de Medellín."
            ),
            TriviaQuestion(
                id = "223",
                category = "Música",
                question = "¿Qué banda canta 'Hotel California'?",
                answers = listOf("Eagles", "The Beatles", "Led Zeppelin", "Queen"),
                correctIndex = 0,
                hint = "El tema es un clásico del rock de los 70."
            ),
            TriviaQuestion(
                id = "224",
                category = "Música",
                question = "¿Qué cantante lanzó la canción 'Shape of You'?",
                answers = listOf("Ed Sheeran", "Shawn Mendes", "Sam Smith", "Harry Styles"),
                correctIndex = 0,
                hint = "Es pelirrojo y británico."
            ),
            TriviaQuestion(
                id = "225",
                category = "Música",
                question = "¿Quién es el rey del pop?",
                answers = listOf("Michael Jackson", "Prince", "Elvis Presley", "Bruno Mars"),
                correctIndex = 0,
                hint = "Famoso por su 'moonwalk'."
            ),

            // 📚 Historia
            TriviaQuestion(
                id = "226",
                category = "Historia",
                question = "¿Quién fue el primer presidente de los Estados Unidos?",
                answers = listOf("George Washington", "Abraham Lincoln", "John Adams", "Thomas Jefferson"),
                correctIndex = 0,
                hint = "Aparece en el billete de un dólar."
            ),
            TriviaQuestion(
                id = "227",
                category = "Historia",
                question = "¿En qué año comenzó la Segunda Guerra Mundial?",
                answers = listOf("1939", "1941", "1914", "1945"),
                correctIndex = 0,
                hint = "El conflicto empezó con la invasión de Polonia."
            ),
            TriviaQuestion(
                id = "228",
                category = "Historia",
                question = "¿Qué civilización construyó las pirámides de Egipto?",
                answers = listOf("Egipcia", "Maya", "Inca", "Griega"),
                correctIndex = 0,
                hint = "Se desarrolló a orillas del Nilo."
            ),
            TriviaQuestion(
                id = "229",
                category = "Historia",
                question = "¿Quién fue conocido como 'El Libertador' de América del Sur?",
                answers = listOf("Simón Bolívar", "José de San Martín", "Antonio José de Sucre", "Francisco de Miranda"),
                correctIndex = 0,
                hint = "Lideró la independencia de Venezuela y Colombia."
            ),
            TriviaQuestion(
                id = "230",
                category = "Historia",
                question = "¿Qué muralla fue construida para proteger China de invasiones?",
                answers = listOf("La Gran Muralla China", "Muralla de Xi’an", "Muralla de Pekín", "Muralla del Dragón"),
                correctIndex = 0,
                hint = "Es visible desde el espacio según la leyenda."
            ),
            // 🌍 Cultura general y curiosidades
            TriviaQuestion(
                id = "301",
                category = "Cultura General",
                question = "¿Cuál es el idioma más hablado del mundo como lengua materna?",
                answers = listOf("Chino mandarín", "Inglés", "Español", "Hindú"),
                correctIndex = 0,
                hint = "Más de mil millones de personas lo hablan."
            ),
            TriviaQuestion(
                id = "302",
                category = "Cultura General",
                question = "¿Qué instrumento musical tiene teclas blancas y negras?",
                answers = listOf("Violín", "Guitarra", "Piano", "Arpa"),
                correctIndex = 2,
                hint = "Se toca con las manos, no con cuerdas frotadas."
            ),
            TriviaQuestion(
                id = "303",
                category = "Cultura General",
                question = "¿Qué país es famoso por la Torre Eiffel?",
                answers = listOf("Italia", "España", "Francia", "Bélgica"),
                correctIndex = 2,
                hint = "Su capital es París."
            ),
            TriviaQuestion(
                id = "304",
                category = "Cultura General",
                question = "¿En qué país nació el tango?",
                answers = listOf("Argentina", "Uruguay", "Chile", "España"),
                correctIndex = 0,
                hint = "Carlos Gardel fue uno de sus máximos exponentes."
            ),
            TriviaQuestion(
                id = "305",
                category = "Cultura General",
                question = "¿Cuál es la moneda oficial de Japón?",
                answers = listOf("Yen", "Won", "Dólar", "Yuan"),
                correctIndex = 0,
                hint = "Su símbolo es ¥."
            ),

            // ⚽ Deportes y fútbol
            TriviaQuestion(
                id = "306",
                category = "Deportes",
                question = "¿Qué selección ganó el Mundial de Fútbol 2022?",
                answers = listOf("Francia", "Argentina", "Brasil", "Croacia"),
                correctIndex = 1,
                hint = "Su capitán fue Lionel Messi."
            ),
            TriviaQuestion(
                id = "307",
                category = "Deportes",
                question = "¿Cuántos jugadores hay en un equipo de voleibol en la cancha?",
                answers = listOf("5", "6", "7", "8"),
                correctIndex = 1,
                hint = "Tres jugadores suelen estar cerca de la red."
            ),
            TriviaQuestion(
                id = "308",
                category = "Deportes",
                question = "¿En qué deporte se usa una raqueta y una pelota amarilla?",
                answers = listOf("Tenis", "Ping Pong", "Bádminton", "Squash"),
                correctIndex = 0,
                hint = "Se juega en canchas de arcilla o pasto."
            ),
            TriviaQuestion(
                id = "309",
                category = "Deportes",
                question = "¿Qué país ha ganado más Copas del Mundo de fútbol?",
                answers = listOf("Alemania", "Brasil", "Italia", "Argentina"),
                correctIndex = 1,
                hint = "Tiene cinco títulos mundiales."
            ),
            TriviaQuestion(
                id = "310",
                category = "Deportes",
                question = "¿Qué deportista es apodado 'El Rey del Fútbol'?",
                answers = listOf("Pelé", "Maradona", "Cristiano Ronaldo", "Messi"),
                correctIndex = 0,
                hint = "Fue tricampeón mundial con Brasil."
            ),

            // 📚 Historia y política
            TriviaQuestion(
                id = "311",
                category = "Historia",
                question = "¿Qué civilización construyó Machu Picchu?",
                answers = listOf("Azteca", "Inca", "Maya", "Olmeca"),
                correctIndex = 1,
                hint = "Se ubica en los Andes peruanos."
            ),
            TriviaQuestion(
                id = "312",
                category = "Historia",
                question = "¿Qué país fue liderado por Fidel Castro?",
                answers = listOf("Venezuela", "México", "Cuba", "Chile"),
                correctIndex = 2,
                hint = "Está en el Caribe."
            ),
            TriviaQuestion(
                id = "313",
                category = "Historia",
                question = "¿Quién fue asesinado en Dallas en 1963?",
                answers = listOf("John F. Kennedy", "Martin Luther King", "Malcolm X", "Abraham Lincoln"),
                correctIndex = 0,
                hint = "Era presidente de Estados Unidos."
            ),
            TriviaQuestion(
                id = "314",
                category = "Historia",
                question = "¿Qué país colonizó gran parte de Sudamérica en el siglo XVI?",
                answers = listOf("España", "Portugal", "Francia", "Inglaterra"),
                correctIndex = 0,
                hint = "Su idioma aún predomina en la región."
            ),
            TriviaQuestion(
                id = "315",
                category = "Historia",
                question = "¿Quién fue el libertador de Argentina y Chile?",
                answers = listOf("Simón Bolívar", "José de San Martín", "Bernardo O’Higgins", "Manuel Belgrano"),
                correctIndex = 1,
                hint = "Cruzó los Andes con su ejército."
            ),

            // 🌌 Universo y ciencia
            TriviaQuestion(
                id = "316",
                category = "Universo",
                question = "¿Qué estrella está más cerca de la Tierra?",
                answers = listOf("Sol", "Sirio", "Alfa Centauri", "Betelgeuse"),
                correctIndex = 0,
                hint = "Sin ella no habría vida aquí."
            ),
            TriviaQuestion(
                id = "317",
                category = "Universo",
                question = "¿Cómo se llama nuestra galaxia?",
                answers = listOf("Vía Láctea", "Andrómeda", "Sombrero", "Triángulo"),
                correctIndex = 0,
                hint = "Su nombre proviene de la mitología griega."
            ),
            TriviaQuestion(
                id = "318",
                category = "Universo",
                question = "¿Qué planeta tiene los anillos más visibles?",
                answers = listOf("Júpiter", "Saturno", "Urano", "Neptuno"),
                correctIndex = 1,
                hint = "Sus anillos son de hielo y polvo."
            ),
            TriviaQuestion(
                id = "319",
                category = "Universo",
                question = "¿Qué fuerza mantiene a los planetas girando alrededor del Sol?",
                answers = listOf("Gravedad", "Magnetismo", "Rotación", "Inercia"),
                correctIndex = 0,
                hint = "Fue explicada por Newton."
            ),
            TriviaQuestion(
                id = "320",
                category = "Universo",
                question = "¿Cuál es el satélite natural de la Tierra?",
                answers = listOf("La Luna", "Europa", "Titán", "Fobos"),
                correctIndex = 0,
                hint = "Influye en las mareas."
            ),

            // 🎥 Cine y televisión
            TriviaQuestion(
                id = "321",
                category = "Cine",
                question = "¿Cómo se llama el personaje principal de 'Piratas del Caribe'?",
                answers = listOf("Jack Sparrow", "Will Turner", "Barbossa", "Davy Jones"),
                correctIndex = 0,
                hint = "Es un pirata excéntrico interpretado por Johnny Depp."
            ),
            TriviaQuestion(
                id = "322",
                category = "Cine",
                question = "¿Qué película ganó el Oscar a mejor película en 1998?",
                answers = listOf("Titanic", "Gladiador", "Matrix", "Forrest Gump"),
                correctIndex = 0,
                hint = "Protagonizada por Leonardo DiCaprio."
            ),
            TriviaQuestion(
                id = "323",
                category = "Cine",
                question = "¿En qué ciudad vive Batman?",
                answers = listOf("Gotham", "Metrópolis", "Central City", "Nueva York"),
                correctIndex = 0,
                hint = "Una ciudad ficticia inspirada en Nueva York."
            ),
            TriviaQuestion(
                id = "324",
                category = "Cine",
                question = "¿Qué película animada tiene como protagonista a un león llamado Simba?",
                answers = listOf("Madagascar", "El Rey León", "Zootopia", "Tarzán"),
                correctIndex = 1,
                hint = "La canción 'Hakuna Matata' aparece en ella."
            ),
            TriviaQuestion(
                id = "325",
                category = "Cine",
                question = "¿Quién dirigió la trilogía de 'El Señor de los Anillos'?",
                answers = listOf("Peter Jackson", "Steven Spielberg", "James Cameron", "George Lucas"),
                correctIndex = 0,
                hint = "Es originario de Nueva Zelanda."
            ),

            // 🎨 Arte y literatura
            TriviaQuestion(
                id = "326",
                category = "Arte",
                question = "¿Qué pintor cortó parte de su oreja?",
                answers = listOf("Vincent van Gogh", "Picasso", "Dalí", "Rembrandt"),
                correctIndex = 0,
                hint = "Era holandés y pintó 'La noche estrellada'."
            ),
            TriviaQuestion(
                id = "327",
                category = "Literatura",
                question = "¿Quién escribió 'Don Quijote de la Mancha'?",
                answers = listOf("Miguel de Cervantes", "Gabriel García Márquez", "Lope de Vega", "Pablo Neruda"),
                correctIndex = 0,
                hint = "Es considerado el padre de la novela moderna."
            ),
            TriviaQuestion(
                id = "328",
                category = "Literatura",
                question = "¿Qué escritor colombiano ganó el Nobel de Literatura en 1982?",
                answers = listOf("Gabriel García Márquez", "Mario Vargas Llosa", "Jorge Luis Borges", "Isabel Allende"),
                correctIndex = 0,
                hint = "Autor de 'Cien años de soledad'."
            ),
            TriviaQuestion(
                id = "329",
                category = "Arte",
                question = "¿En qué país nació Pablo Picasso?",
                answers = listOf("España", "Francia", "Italia", "México"),
                correctIndex = 0,
                hint = "Nació en Málaga."
            ),
            TriviaQuestion(
                id = "330",
                category = "Arte",
                question = "¿Qué técnica utiliza pequeños puntos de color para formar imágenes?",
                answers = listOf("Puntillismo", "Cubismo", "Surrealismo", "Impresionismo"),
                correctIndex = 0,
                hint = "Fue usada por Georges Seurat."
            ),
            // 📖 Biblia y religión
            TriviaQuestion(
                id = "401",
                category = "Biblia",
                question = "¿Quién construyó el arca para sobrevivir al diluvio?",
                answers = listOf("Noé", "Abraham", "Moisés", "David"),
                correctIndex = 0,
                hint = "Dios le ordenó construirla para salvar a su familia y a los animales."
            ),
            TriviaQuestion(
                id = "402",
                category = "Biblia",
                question = "¿En qué ciudad nació Jesús según la Biblia?",
                answers = listOf("Belén", "Nazaret", "Jerusalén", "Egipto"),
                correctIndex = 0,
                hint = "Allí también nacería el rey David."
            ),
            TriviaQuestion(
                id = "403",
                category = "Biblia",
                question = "¿Quién fue tragado por un gran pez o ballena?",
                answers = listOf("Jonás", "Pedro", "Daniel", "Elías"),
                correctIndex = 0,
                hint = "Fue enviado a predicar a Nínive."
            ),
            TriviaQuestion(
                id = "404",
                category = "Biblia",
                question = "¿Qué apóstol negó a Jesús tres veces?",
                answers = listOf("Pedro", "Juan", "Andrés", "Santiago"),
                correctIndex = 0,
                hint = "Luego lloró amargamente por su error."
            ),
            TriviaQuestion(
                id = "405",
                category = "Biblia",
                question = "¿Cuál fue el primer milagro de Jesús?",
                answers = listOf("Convertir el agua en vino", "Caminar sobre el agua", "Resucitar a Lázaro", "Multiplicar los panes"),
                correctIndex = 0,
                hint = "Ocurrió en las bodas de Caná."
            ),

            // 💻 Tecnología y ciencia moderna
            TriviaQuestion(
                id = "406",
                category = "Tecnología",
                question = "¿Qué empresa desarrolló el sistema operativo Android?",
                answers = listOf("Google", "Apple", "Microsoft", "Samsung"),
                correctIndex = 0,
                hint = "Fue comprada en 2005 por una gran compañía estadounidense."
            ),
            TriviaQuestion(
                id = "407",
                category = "Tecnología",
                question = "¿Qué significa la sigla 'USB'?",
                answers = listOf("Universal Serial Bus", "United System Backup", "User Smart Base", "Universal Storage Block"),
                correctIndex = 0,
                hint = "Es un tipo de conexión estándar para dispositivos electrónicos."
            ),
            TriviaQuestion(
                id = "408",
                category = "Ciencia",
                question = "¿Qué gas respiramos los humanos para sobrevivir?",
                answers = listOf("Oxígeno", "Dióxido de carbono", "Hidrógeno", "Nitrógeno"),
                correctIndex = 0,
                hint = "Representa alrededor del 21% del aire."
            ),
            TriviaQuestion(
                id = "409",
                category = "Ciencia",
                question = "¿Cuál es el metal más liviano de la Tierra?",
                answers = listOf("Litio", "Aluminio", "Hierro", "Cobre"),
                correctIndex = 0,
                hint = "Se usa en baterías recargables."
            ),
            TriviaQuestion(
                id = "410",
                category = "Ciencia",
                question = "¿Cuál es el órgano más grande del cuerpo humano?",
                answers = listOf("La piel", "El corazón", "El hígado", "El cerebro"),
                correctIndex = 0,
                hint = "Cubre todo el cuerpo y lo protege."
            ),

            // 🎶 Música y cultura pop
            TriviaQuestion(
                id = "411",
                category = "Música",
                question = "¿Qué cantante argentino es conocido por la canción 'De música ligera'?",
                answers = listOf("Gustavo Cerati", "Charly García", "Andrés Calamaro", "Fito Páez"),
                correctIndex = 0,
                hint = "Fue el líder de Soda Stereo."
            ),
            TriviaQuestion(
                id = "412",
                category = "Música",
                question = "¿Qué grupo británico compuso la canción 'Hey Jude'?",
                answers = listOf("The Beatles", "The Rolling Stones", "Queen", "Oasis"),
                correctIndex = 0,
                hint = "Estaban formados por John, Paul, George y Ringo."
            ),
            TriviaQuestion(
                id = "413",
                category = "Música",
                question = "¿Qué cantante colombiana es famosa por 'Hips Don't Lie'?",
                answers = listOf("Shakira", "Karol G", "Greeicy", "Paulina Rubio"),
                correctIndex = 0,
                hint = "También interpretó 'Waka Waka'."
            ),
            TriviaQuestion(
                id = "414",
                category = "Música",
                question = "¿De qué país es originario el reguetón?",
                answers = listOf("Puerto Rico", "Colombia", "Panamá", "Cuba"),
                correctIndex = 0,
                hint = "Artistas como Daddy Yankee lo popularizaron."
            ),
            TriviaQuestion(
                id = "415",
                category = "Música",
                question = "¿Quién es conocido como 'El Rey del Pop'?",
                answers = listOf("Michael Jackson", "Elvis Presley", "Prince", "Justin Timberlake"),
                correctIndex = 0,
                hint = "Famoso por 'Thriller'."
            ),

            // 📺 Series y cine moderno
            TriviaQuestion(
                id = "416",
                category = "Series",
                question = "¿Cómo se llama el protagonista de 'Breaking Bad'?",
                answers = listOf("Walter White", "Jesse Pinkman", "Saul Goodman", "Hank Schrader"),
                correctIndex = 0,
                hint = "También es conocido como Heisenberg."
            ),
            TriviaQuestion(
                id = "417",
                category = "Cine",
                question = "¿Qué película de Pixar tiene a un robot que limpia basura en la Tierra?",
                answers = listOf("WALL·E", "Toy Story", "Cars", "Los Increíbles"),
                correctIndex = 0,
                hint = "Se enamora de una robot llamada EVA."
            ),
            TriviaQuestion(
                id = "418",
                category = "Cine",
                question = "¿Quién interpreta a Iron Man en el Universo Marvel?",
                answers = listOf("Robert Downey Jr.", "Chris Evans", "Mark Ruffalo", "Tom Holland"),
                correctIndex = 0,
                hint = "Su personaje se llama Tony Stark."
            ),
            TriviaQuestion(
                id = "419",
                category = "Cine",
                question = "¿Qué película ganó el Oscar a mejor película en 2020?",
                answers = listOf("Parásitos", "1917", "Joker", "Once Upon a Time in Hollywood"),
                correctIndex = 0,
                hint = "Es una película surcoreana."
            ),
            TriviaQuestion(
                id = "420",
                category = "Cine",
                question = "¿Quién fue el villano principal en 'Avengers: Endgame'?",
                answers = listOf("Thanos", "Ultron", "Loki", "Hela"),
                correctIndex = 0,
                hint = "Buscaba reunir las Gemas del Infinito."
            ),

            // 🌎 Geografía y naturaleza
            TriviaQuestion(
                id = "421",
                category = "Geografía",
                question = "¿Cuál es el país más grande de Sudamérica?",
                answers = listOf("Brasil", "Argentina", "Perú", "Colombia"),
                correctIndex = 0,
                hint = "Su idioma oficial es el portugués."
            ),
            TriviaQuestion(
                id = "422",
                category = "Geografía",
                question = "¿Qué océano se encuentra al oeste de Sudamérica?",
                answers = listOf("Pacífico", "Atlántico", "Índico", "Ártico"),
                correctIndex = 0,
                hint = "Chile y Perú tienen costa en él."
            ),
            TriviaQuestion(
                id = "423",
                category = "Naturaleza",
                question = "¿Qué animal es conocido por su capacidad de cambiar de color?",
                answers = listOf("Camaleón", "Pulpo", "Rana", "Lagarto"),
                correctIndex = 0,
                hint = "Su habilidad se llama mimetismo."
            ),
            TriviaQuestion(
                id = "424",
                category = "Naturaleza",
                question = "¿Cuál es el mamífero más grande del mundo?",
                answers = listOf("Ballena azul", "Elefante africano", "Orca", "Rinoceronte"),
                correctIndex = 0,
                hint = "Puede superar los 30 metros de largo."
            ),
            TriviaQuestion(
                id = "425",
                category = "Geografía",
                question = "¿Cuál es la capital de Ecuador?",
                answers = listOf("Quito", "Guayaquil", "Lima", "Bogotá"),
                correctIndex = 0,
                hint = "Está situada a más de 2.800 metros sobre el nivel del mar."
            ),

            // 🧠 Cultura y curiosidades
            TriviaQuestion(
                id = "426",
                category = "Cultura",
                question = "¿En qué país se originó la samba?",
                answers = listOf("Brasil", "México", "Venezuela", "España"),
                correctIndex = 0,
                hint = "Se baila durante el Carnaval de Río."
            ),
            TriviaQuestion(
                id = "427",
                category = "Cultura",
                question = "¿Cuál es el animal nacional de Argentina?",
                answers = listOf("Hornero", "Cóndor", "Jaguar", "Flamenco"),
                correctIndex = 0,
                hint = "Es un pequeño pájaro constructor de nidos de barro."
            ),
            TriviaQuestion(
                id = "428",
                category = "Cultura",
                question = "¿Qué bebida es típica del sur de Sudamérica y se comparte con un mate?",
                answers = listOf("Yerba mate", "Café", "Té verde", "Cacao"),
                correctIndex = 0,
                hint = "Se toma caliente y se pasa entre amigos."
            ),
            TriviaQuestion(
                id = "429",
                category = "Cultura",
                question = "¿Cuál es la capital de México?",
                answers = listOf("Ciudad de México", "Guadalajara", "Monterrey", "Cancún"),
                correctIndex = 0,
                hint = "Está construida sobre los restos de Tenochtitlán."
            ),
            TriviaQuestion(
                id = "430",
                category = "Cultura",
                question = "¿Qué país sudamericano tiene forma de una larga franja entre el mar y la cordillera?",
                answers = listOf("Chile", "Perú", "Argentina", "Ecuador"),
                correctIndex = 0,
                hint = "Su capital es Santiago."
            ),
            // 📖 Biblia y religión (nivel intermedio)
            TriviaQuestion(
                id = "501",
                category = "Biblia",
                question = "¿Quién fue vendido por sus hermanos y llegó a ser gobernador en Egipto?",
                answers = listOf("José", "Moisés", "Jacob", "Abraham"),
                correctIndex = 0,
                hint = "Interpretaba los sueños del faraón."
            ),
            TriviaQuestion(
                id = "502",
                category = "Biblia",
                question = "¿Cuál era el nombre del apóstol que antes de seguir a Jesús era recaudador de impuestos?",
                answers = listOf("Mateo", "Pedro", "Tomás", "Andrés"),
                correctIndex = 0,
                hint = "También se le llama Leví en algunos evangelios."
            ),
            TriviaQuestion(
                id = "503",
                category = "Biblia",
                question = "¿Qué profeta fue llevado al cielo en un carro de fuego?",
                answers = listOf("Elías", "Isaías", "Ezequiel", "Daniel"),
                correctIndex = 0,
                hint = "Su discípulo fue Eliseo."
            ),
            TriviaQuestion(
                id = "504",
                category = "Biblia",
                question = "¿Cuántos días y noches estuvo Jesús en el desierto?",
                answers = listOf("40", "30", "21", "7"),
                correctIndex = 0,
                hint = "Durante ese tiempo fue tentado por el diablo."
            ),
            TriviaQuestion(
                id = "505",
                category = "Biblia",
                question = "¿Qué libro de la Biblia narra la creación del mundo?",
                answers = listOf("Génesis", "Éxodo", "Levítico", "Números"),
                correctIndex = 0,
                hint = "Es el primer libro de la Biblia."
            ),

            // ⚽ Deportes y fútbol
            TriviaQuestion(
                id = "506",
                category = "Deportes",
                question = "¿En qué país nació Lionel Messi?",
                answers = listOf("Argentina", "Uruguay", "España", "Brasil"),
                correctIndex = 0,
                hint = "Es de Rosario, Santa Fe."
            ),
            TriviaQuestion(
                id = "507",
                category = "Deportes",
                question = "¿Cuántos jugadores tiene un equipo de fútbol en el campo?",
                answers = listOf("11", "10", "12", "9"),
                correctIndex = 0,
                hint = "Incluye al arquero."
            ),
            TriviaQuestion(
                id = "508",
                category = "Deportes",
                question = "¿Qué país ganó el Mundial de Fútbol en 2014?",
                answers = listOf("Alemania", "Argentina", "Brasil", "España"),
                correctIndex = 0,
                hint = "Venció a Argentina en la final con un gol de Götze."
            ),
            TriviaQuestion(
                id = "509",
                category = "Deportes",
                question = "¿Qué selección tiene más Copas del Mundo?",
                answers = listOf("Brasil", "Alemania", "Italia", "Argentina"),
                correctIndex = 0,
                hint = "Ganó su quinto título en 2002."
            ),
            TriviaQuestion(
                id = "510",
                category = "Deportes",
                question = "¿Qué jugador fue apodado 'El Fenómeno'?",
                answers = listOf("Ronaldo Nazário", "Ronaldinho", "Romário", "Neymar"),
                correctIndex = 0,
                hint = "Brilló en los mundiales de 1998 y 2002."
            ),

            // 🎬 Cine y televisión
            TriviaQuestion(
                id = "511",
                category = "Cine",
                question = "¿En qué película aparece el personaje Jack Sparrow?",
                answers = listOf("Piratas del Caribe", "El Náufrago", "Titanic", "Gladiador"),
                correctIndex = 0,
                hint = "Protagonizada por Johnny Depp."
            ),
            TriviaQuestion(
                id = "512",
                category = "Cine",
                question = "¿Qué película argentina ganó el Óscar a mejor película extranjera en 2010?",
                answers = listOf("El secreto de sus ojos", "Relatos salvajes", "La historia oficial", "Nueve reinas"),
                correctIndex = 0,
                hint = "Protagonizada por Ricardo Darín."
            ),
            TriviaQuestion(
                id = "513",
                category = "Cine",
                question = "¿Quién dirigió la película 'Titanic'?",
                answers = listOf("James Cameron", "Steven Spielberg", "Ridley Scott", "Martin Scorsese"),
                correctIndex = 0,
                hint = "También dirigió 'Avatar'."
            ),
            TriviaQuestion(
                id = "514",
                category = "Cine",
                question = "¿Qué película animada popularizó la frase 'Hakuna Matata'?",
                answers = listOf("El Rey León", "Madagascar", "Aladdín", "Toy Story"),
                correctIndex = 0,
                hint = "El protagonista es un joven león."
            ),
            TriviaQuestion(
                id = "515",
                category = "Cine",
                question = "¿En qué película un científico crea un dinosaurio en un parque temático?",
                answers = listOf("Jurassic Park", "King Kong", "Godzilla", "Avatar"),
                correctIndex = 0,
                hint = "Fue dirigida por Steven Spielberg."
            ),

            // 🌎 Historia latinoamericana
            TriviaQuestion(
                id = "516",
                category = "Historia",
                question = "¿Quién fue el libertador de varios países de Sudamérica?",
                answers = listOf("Simón Bolívar", "José de San Martín", "Antonio José de Sucre", "Bernardo O'Higgins"),
                correctIndex = 0,
                hint = "Lideró campañas en Venezuela, Colombia y Perú."
            ),
            TriviaQuestion(
                id = "517",
                category = "Historia",
                question = "¿En qué año se independizó Argentina de España?",
                answers = listOf("1816", "1810", "1821", "1824"),
                correctIndex = 0,
                hint = "Se firmó en Tucumán."
            ),
            TriviaQuestion(
                id = "518",
                category = "Historia",
                question = "¿Qué civilización construyó Machu Picchu?",
                answers = listOf("Los incas", "Los mayas", "Los aztecas", "Los olmecas"),
                correctIndex = 0,
                hint = "Su capital era Cusco."
            ),
            TriviaQuestion(
                id = "519",
                category = "Historia",
                question = "¿Quién fue el primer emperador del Imperio Azteca?",
                answers = listOf("Acamapichtli", "Moctezuma", "Itzcóatl", "Ahuitzotl"),
                correctIndex = 0,
                hint = "Gobernó en Tenochtitlán en el siglo XIV."
            ),
            TriviaQuestion(
                id = "520",
                category = "Historia",
                question = "¿Qué país fue el último en abolir la esclavitud en América?",
                answers = listOf("Brasil", "Cuba", "Estados Unidos", "México"),
                correctIndex = 0,
                hint = "Lo hizo oficialmente en 1888."
            ),

            // 🌌 Universo y ciencia
            TriviaQuestion(
                id = "521",
                category = "Ciencia",
                question = "¿Qué estrella está más cerca de la Tierra?",
                answers = listOf("El Sol", "Alfa Centauri", "Sirius", "Betelgeuse"),
                correctIndex = 0,
                hint = "Nos da luz y calor cada día."
            ),
            TriviaQuestion(
                id = "522",
                category = "Ciencia",
                question = "¿Qué planeta tiene los anillos más visibles?",
                answers = listOf("Saturno", "Urano", "Júpiter", "Neptuno"),
                correctIndex = 0,
                hint = "Es el sexto planeta del sistema solar."
            ),
            TriviaQuestion(
                id = "523",
                category = "Ciencia",
                question = "¿Qué científico propuso la teoría de la relatividad?",
                answers = listOf("Albert Einstein", "Isaac Newton", "Galileo Galilei", "Stephen Hawking"),
                correctIndex = 0,
                hint = "Su fórmula más famosa es E=mc²."
            ),
            TriviaQuestion(
                id = "524",
                category = "Ciencia",
                question = "¿Cómo se llama la galaxia donde está el sistema solar?",
                answers = listOf("Vía Láctea", "Andrómeda", "Sagitario A", "Triángulo"),
                correctIndex = 0,
                hint = "Su nombre proviene de una diosa griega de la leche."
            ),
            TriviaQuestion(
                id = "525",
                category = "Ciencia",
                question = "¿Qué planeta es conocido por sus grandes tormentas y su mancha roja?",
                answers = listOf("Júpiter", "Neptuno", "Saturno", "Urano"),
                correctIndex = 0,
                hint = "Es el más grande del sistema solar."
            ),

            // 🎭 Cultura moderna y curiosidades
            TriviaQuestion(
                id = "526",
                category = "Cultura",
                question = "¿Qué país es conocido por el tango?",
                answers = listOf("Argentina", "Uruguay", "Chile", "España"),
                correctIndex = 0,
                hint = "Carlos Gardel lo llevó al mundo."
            ),
            TriviaQuestion(
                id = "527",
                category = "Cultura",
                question = "¿Qué red social se hizo famosa por los videos cortos y virales?",
                answers = listOf("TikTok", "Instagram", "YouTube", "Twitter"),
                correctIndex = 0,
                hint = "Pertenece a la empresa china ByteDance."
            ),
            TriviaQuestion(
                id = "528",
                category = "Cultura",
                question = "¿Qué país produce la mayor cantidad de café en el mundo?",
                answers = listOf("Brasil", "Colombia", "Etiopía", "Vietnam"),
                correctIndex = 0,
                hint = "Su clima tropical es ideal para el cultivo."
            ),
            TriviaQuestion(
                id = "529",
                category = "Cultura",
                question = "¿Qué famosa pintura fue robada del Museo del Louvre en 1911?",
                answers = listOf("La Mona Lisa", "La Última Cena", "El Grito", "La Noche Estrellada"),
                correctIndex = 0,
                hint = "Fue recuperada dos años después."
            ),
            TriviaQuestion(
                id = "530",
                category = "Cultura",
                question = "¿Qué país tiene la mayor cantidad de islas del mundo?",
                answers = listOf("Suecia", "Filipinas", "Indonesia", "Canadá"),
                correctIndex = 0,
                hint = "Tiene más de 200.000 islas."
            ),
            // 📖 Biblia y religión (nivel intermedio)
            TriviaQuestion(
                id = "601",
                category = "Biblia",
                question = "¿Quién construyó un arca para salvar a su familia y a los animales del diluvio?",
                answers = listOf("Noé", "Abraham", "Jacob", "Moisés"),
                correctIndex = 0,
                hint = "Dios le pidió que la hiciera de madera de gofer."
            ),
            TriviaQuestion(
                id = "602",
                category = "Biblia",
                question = "¿Cuál fue el primer milagro de Jesús según el Evangelio de Juan?",
                answers = listOf("Convertir el agua en vino", "Caminar sobre el agua", "Multiplicar los panes", "Curar a un ciego"),
                correctIndex = 0,
                hint = "Ocurrió en una boda en Caná de Galilea."
            ),
            TriviaQuestion(
                id = "603",
                category = "Biblia",
                question = "¿Quién fue tragado por un gran pez al huir de Dios?",
                answers = listOf("Jonás", "Elías", "Job", "Isaías"),
                correctIndex = 0,
                hint = "Estuvo tres días dentro del pez antes de ser liberado."
            ),
            TriviaQuestion(
                id = "604",
                category = "Biblia",
                question = "¿Cómo se llamaba el gigante derrotado por David?",
                answers = listOf("Goliat", "Sansón", "Saúl", "Nabucodonosor"),
                correctIndex = 0,
                hint = "David lo venció con una honda y una piedra."
            ),
            TriviaQuestion(
                id = "605",
                category = "Biblia",
                question = "¿En qué ciudad nació Jesús?",
                answers = listOf("Belén", "Nazaret", "Jerusalén", "Jericó"),
                correctIndex = 0,
                hint = "José y María viajaron allí para el censo."
            ),

            // 🎬 Cine y cultura popular
            TriviaQuestion(
                id = "606",
                category = "Cine",
                question = "¿Qué película popularizó la frase 'Yo soy tu padre'?",
                answers = listOf("Star Wars: El Imperio Contraataca", "Matrix", "Avatar", "Blade Runner"),
                correctIndex = 0,
                hint = "La dice Darth Vader a Luke Skywalker."
            ),
            TriviaQuestion(
                id = "607",
                category = "Cine",
                question = "¿En qué película de Disney aparece el personaje Elsa?",
                answers = listOf("Frozen", "Encanto", "Moana", "Rapunzel"),
                correctIndex = 0,
                hint = "Su canción más famosa es 'Libre soy'."
            ),
            TriviaQuestion(
                id = "608",
                category = "Cine",
                question = "¿Quién interpreta a Tony Stark en las películas de Marvel?",
                answers = listOf("Robert Downey Jr.", "Chris Evans", "Chris Hemsworth", "Tom Holland"),
                correctIndex = 0,
                hint = "También actuó en 'Sherlock Holmes'."
            ),
            TriviaQuestion(
                id = "609",
                category = "Cine",
                question = "¿Qué película animada cuenta la historia de un robot que limpia la Tierra?",
                answers = listOf("WALL·E", "Up", "Ratatouille", "Los Increíbles"),
                correctIndex = 0,
                hint = "Fue producida por Pixar."
            ),
            TriviaQuestion(
                id = "610",
                category = "Cine",
                question = "¿Qué actriz interpreta a Hermione Granger en la saga de Harry Potter?",
                answers = listOf("Emma Watson", "Natalie Portman", "Keira Knightley", "Anne Hathaway"),
                correctIndex = 0,
                hint = "También participó en 'La Bella y la Bestia'."
            ),

            // ⚽ Fútbol latinoamericano
            TriviaQuestion(
                id = "611",
                category = "Fútbol",
                question = "¿Qué club argentino tiene más títulos de Copa Libertadores?",
                answers = listOf("Independiente", "Boca Juniors", "River Plate", "Racing Club"),
                correctIndex = 0,
                hint = "Es conocido como 'El Rey de Copas'."
            ),
            TriviaQuestion(
                id = "612",
                category = "Fútbol",
                question = "¿Qué selección ganó la Copa América 2021?",
                answers = listOf("Argentina", "Brasil", "Uruguay", "Chile"),
                correctIndex = 0,
                hint = "Venció a Brasil en el Maracaná."
            ),
            TriviaQuestion(
                id = "613",
                category = "Fútbol",
                question = "¿En qué país se jugó el Mundial de 1970?",
                answers = listOf("México", "Alemania", "Argentina", "Italia"),
                correctIndex = 0,
                hint = "Pelé ganó su tercer mundial allí."
            ),
            TriviaQuestion(
                id = "614",
                category = "Fútbol",
                question = "¿Qué futbolista colombiano es conocido como 'El Pibe'?",
                answers = listOf("Carlos Valderrama", "James Rodríguez", "Radamel Falcao", "Freddy Rincón"),
                correctIndex = 0,
                hint = "Su cabello rubio y rizado es icónico."
            ),
            TriviaQuestion(
                id = "615",
                category = "Fútbol",
                question = "¿Qué jugador argentino usó la camiseta número 10 en el Mundial de 1986?",
                answers = listOf("Diego Maradona", "Mario Kempes", "Ricardo Bochini", "Jorge Valdano"),
                correctIndex = 0,
                hint = "Anotó el 'Gol del Siglo' contra Inglaterra."
            ),

            // 🌎 Cultura general y geografía
            TriviaQuestion(
                id = "616",
                category = "Geografía",
                question = "¿Cuál es la capital de Uruguay?",
                answers = listOf("Montevideo", "Asunción", "Buenos Aires", "Santiago"),
                correctIndex = 0,
                hint = "Está ubicada junto al Río de la Plata."
            ),
            TriviaQuestion(
                id = "617",
                category = "Geografía",
                question = "¿Qué país sudamericano no tiene salida al mar?",
                answers = listOf("Paraguay", "Ecuador", "Chile", "Venezuela"),
                correctIndex = 0,
                hint = "Su capital es Asunción."
            ),
            TriviaQuestion(
                id = "618",
                category = "Geografía",
                question = "¿Cuál es el país más grande de Sudamérica?",
                answers = listOf("Brasil", "Argentina", "Perú", "Colombia"),
                correctIndex = 0,
                hint = "Ocupa casi la mitad del continente."
            ),
            TriviaQuestion(
                id = "619",
                category = "Geografía",
                question = "¿Cuál es el idioma oficial de Brasil?",
                answers = listOf("Portugués", "Español", "Francés", "Inglés"),
                correctIndex = 0,
                hint = "Difiere del resto de Sudamérica."
            ),
            TriviaQuestion(
                id = "620",
                category = "Geografía",
                question = "¿Qué cordillera atraviesa varios países de Sudamérica?",
                answers = listOf("Los Andes", "El Himalaya", "Los Alpes", "Las Rocosas"),
                correctIndex = 0,
                hint = "Se extiende desde Venezuela hasta Chile."
            ),

            // 🌌 Ciencia y universo
            TriviaQuestion(
                id = "621",
                category = "Ciencia",
                question = "¿Qué gas respiramos los humanos para vivir?",
                answers = listOf("Oxígeno", "Nitrógeno", "Dióxido de carbono", "Hidrógeno"),
                correctIndex = 0,
                hint = "Constituye el 21% del aire."
            ),
            TriviaQuestion(
                id = "622",
                category = "Ciencia",
                question = "¿Cuál es el metal más ligero?",
                answers = listOf("Litio", "Aluminio", "Magnesio", "Cobre"),
                correctIndex = 0,
                hint = "Se usa en baterías recargables."
            ),
            TriviaQuestion(
                id = "623",
                category = "Ciencia",
                question = "¿Qué instrumento mide la presión atmosférica?",
                answers = listOf("Barómetro", "Termómetro", "Higrómetro", "Anemómetro"),
                correctIndex = 0,
                hint = "Se usa en meteorología."
            ),
            TriviaQuestion(
                id = "624",
                category = "Ciencia",
                question = "¿Cómo se llama el satélite natural de la Tierra?",
                answers = listOf("La Luna", "Europa", "Titán", "Io"),
                correctIndex = 0,
                hint = "Influye en las mareas."
            ),
            TriviaQuestion(
                id = "625",
                category = "Ciencia",
                question = "¿Qué planeta es el más cercano al Sol?",
                answers = listOf("Mercurio", "Venus", "Tierra", "Marte"),
                correctIndex = 0,
                hint = "No tiene atmósfera significativa."
            ),

            // 🎵 Música latina y global
            TriviaQuestion(
                id = "626",
                category = "Música",
                question = "¿Qué cantante es conocido como 'El Sol de México'?",
                answers = listOf("Luis Miguel", "Juan Gabriel", "Chayanne", "Vicente Fernández"),
                correctIndex = 0,
                hint = "Cantó 'La incondicional'."
            ),
            TriviaQuestion(
                id = "627",
                category = "Música",
                question = "¿Qué artista colombiana interpretó la canción 'Waka Waka'?",
                answers = listOf("Shakira", "Karol G", "Paulina Rubio", "Thalía"),
                correctIndex = 0,
                hint = "Fue el himno del Mundial 2010."
            ),
            TriviaQuestion(
                id = "628",
                category = "Música",
                question = "¿Qué banda británica compuso la canción 'Bohemian Rhapsody'?",
                answers = listOf("Queen", "The Beatles", "Pink Floyd", "Rolling Stones"),
                correctIndex = 0,
                hint = "Su vocalista fue Freddie Mercury."
            ),
            TriviaQuestion(
                id = "629",
                category = "Música",
                question = "¿De qué país es el cantante Bad Bunny?",
                answers = listOf("Puerto Rico", "República Dominicana", "México", "Colombia"),
                correctIndex = 0,
                hint = "Su nombre real es Benito Antonio Martínez."
            ),
            TriviaQuestion(
                id = "630",
                category = "Música",
                question = "¿Qué grupo mexicano cantó 'Cómo te voy a olvidar'?",
                answers = listOf("Los Ángeles Azules", "Maná", "Los Tigres del Norte", "Camila"),
                correctIndex = 0,
                hint = "Son conocidos por su cumbia romántica."
            ),
            // 📖 Biblia (nivel medio-avanzado)
            TriviaQuestion(
                id = "701",
                category = "Biblia",
                question = "¿Qué apóstol negó a Jesús tres veces antes del amanecer?",
                answers = listOf("Pedro", "Juan", "Tomás", "Andrés"),
                correctIndex = 0,
                hint = "Jesús le dijo: 'Antes que cante el gallo, me negarás tres veces.'"
            ),
            TriviaQuestion(
                id = "702",
                category = "Biblia",
                question = "¿Quién interpretó el sueño del faraón en Egipto?",
                answers = listOf("José", "Daniel", "Moisés", "Jacob"),
                correctIndex = 0,
                hint = "Fue vendido por sus hermanos y luego se convirtió en gobernador."
            ),
            TriviaQuestion(
                id = "703",
                category = "Biblia",
                question = "¿Cuántos días y noches llovió durante el diluvio universal?",
                answers = listOf("40", "7", "12", "100"),
                correctIndex = 0,
                hint = "Fue el mismo número de días que Jesús ayunó en el desierto."
            ),
            TriviaQuestion(
                id = "704",
                category = "Biblia",
                question = "¿Qué mujer se convirtió en estatua de sal?",
                answers = listOf("La esposa de Lot", "Sara", "Rebeca", "Marta"),
                correctIndex = 0,
                hint = "Desobedeció al mirar hacia atrás cuando huían de Sodoma."
            ),
            TriviaQuestion(
                id = "705",
                category = "Biblia",
                question = "¿Quién recibió los Diez Mandamientos?",
                answers = listOf("Moisés", "Abraham", "David", "Elías"),
                correctIndex = 0,
                hint = "Subió al monte Sinaí para encontrarse con Dios."
            ),

            // 🧠 Ciencia y curiosidades
            TriviaQuestion(
                id = "706",
                category = "Ciencia",
                question = "¿Cuál es el órgano más grande del cuerpo humano?",
                answers = listOf("La piel", "El hígado", "El corazón", "El cerebro"),
                correctIndex = 0,
                hint = "Nos protege del entorno exterior."
            ),
            TriviaQuestion(
                id = "707",
                category = "Ciencia",
                question = "¿Cuál es el elemento químico representado con la letra 'O'?",
                answers = listOf("Oxígeno", "Oro", "Osmio", "Ozono"),
                correctIndex = 0,
                hint = "Es vital para la respiración."
            ),
            TriviaQuestion(
                id = "708",
                category = "Ciencia",
                question = "¿Qué planeta tiene los anillos más visibles?",
                answers = listOf("Saturno", "Júpiter", "Urano", "Neptuno"),
                correctIndex = 0,
                hint = "Sus anillos están formados por hielo y polvo."
            ),
            TriviaQuestion(
                id = "709",
                category = "Ciencia",
                question = "¿Qué científico formuló la teoría de la relatividad?",
                answers = listOf("Albert Einstein", "Isaac Newton", "Galileo Galilei", "Stephen Hawking"),
                correctIndex = 0,
                hint = "Su fórmula más famosa es E=mc²."
            ),
            TriviaQuestion(
                id = "710",
                category = "Ciencia",
                question = "¿Qué órgano bombea la sangre por todo el cuerpo?",
                answers = listOf("El corazón", "El cerebro", "El hígado", "El pulmón"),
                correctIndex = 0,
                hint = "Late miles de veces cada día."
            ),

            // 🌎 Cultura latinoamericana
            TriviaQuestion(
                id = "711",
                category = "Cultura",
                question = "¿En qué país se originó el tango?",
                answers = listOf("Argentina", "Uruguay", "Chile", "Cuba"),
                correctIndex = 0,
                hint = "Es muy popular en Buenos Aires."
            ),
            TriviaQuestion(
                id = "712",
                category = "Cultura",
                question = "¿Cuál es el plato típico peruano preparado con pescado crudo marinado en limón?",
                answers = listOf("Ceviche", "Lomo saltado", "Anticucho", "Tiradito"),
                correctIndex = 0,
                hint = "Se sirve frío y acompañado de camote o maíz."
            ),
            TriviaQuestion(
                id = "713",
                category = "Cultura",
                question = "¿Qué país celebra el carnaval de Oruro, reconocido por la UNESCO?",
                answers = listOf("Bolivia", "Brasil", "Colombia", "Paraguay"),
                correctIndex = 0,
                hint = "Su capital constitucional es Sucre."
            ),
            TriviaQuestion(
                id = "714",
                category = "Cultura",
                question = "¿En qué país nació el escritor Gabriel García Márquez?",
                answers = listOf("Colombia", "México", "Perú", "España"),
                correctIndex = 0,
                hint = "Es el autor de 'Cien años de soledad'."
            ),
            TriviaQuestion(
                id = "715",
                category = "Cultura",
                question = "¿Qué instrumento musical es típico de los Andes?",
                answers = listOf("La quena", "El violín", "La guitarra", "El charango"),
                correctIndex = 0,
                hint = "Es una flauta tradicional de caña o hueso."
            ),

            // 🎬 Cine moderno y cultura pop
            TriviaQuestion(
                id = "716",
                category = "Cine",
                question = "¿En qué película de Pixar aparece un chef llamado Remy?",
                answers = listOf("Ratatouille", "Coco", "Toy Story", "Luca"),
                correctIndex = 0,
                hint = "El protagonista es una rata con talento culinario."
            ),
            TriviaQuestion(
                id = "717",
                category = "Cine",
                question = "¿Qué actor interpreta a Jack Sparrow en 'Piratas del Caribe'?",
                answers = listOf("Johnny Depp", "Orlando Bloom", "Brad Pitt", "Tom Cruise"),
                correctIndex = 0,
                hint = "También protagonizó 'Eduardo Manostijeras'."
            ),
            TriviaQuestion(
                id = "718",
                category = "Cine",
                question = "¿Qué película ganó el Óscar a Mejor Película en 2020?",
                answers = listOf("Parásitos", "Joker", "1917", "Once Upon a Time in Hollywood"),
                correctIndex = 0,
                hint = "Es una producción surcoreana."
            ),
            TriviaQuestion(
                id = "719",
                category = "Cine",
                question = "¿Quién dirigió la trilogía de 'El Señor de los Anillos'?",
                answers = listOf("Peter Jackson", "James Cameron", "Christopher Nolan", "Steven Spielberg"),
                correctIndex = 0,
                hint = "También dirigió 'King Kong' (2005)."
            ),
            TriviaQuestion(
                id = "720",
                category = "Cine",
                question = "¿Qué película de Marvel introdujo por primera vez a Black Panther?",
                answers = listOf("Capitán América: Civil War", "Avengers: Endgame", "Iron Man 3", "Thor: Ragnarok"),
                correctIndex = 0,
                hint = "Fue su primera aparición antes de tener su propia película."
            ),

            // 🐾 Animales y naturaleza
            TriviaQuestion(
                id = "721",
                category = "Naturaleza",
                question = "¿Cuál es el mamífero más grande del planeta?",
                answers = listOf("Ballena azul", "Elefante africano", "Orca", "Jirafa"),
                correctIndex = 0,
                hint = "Puede medir más de 30 metros de largo."
            ),
            TriviaQuestion(
                id = "722",
                category = "Naturaleza",
                question = "¿Qué animal pone los huevos más grandes?",
                answers = listOf("Avestruz", "Pingüino emperador", "Gallina", "Tortuga marina"),
                correctIndex = 0,
                hint = "Sus huevos pesan alrededor de 1,5 kg."
            ),
            TriviaQuestion(
                id = "723",
                category = "Naturaleza",
                question = "¿Qué animal es conocido por su lentitud extrema?",
                answers = listOf("Perezoso", "Koala", "Tortuga", "Camaleón"),
                correctIndex = 0,
                hint = "Vive en los árboles de Centro y Sudamérica."
            ),
            TriviaQuestion(
                id = "724",
                category = "Naturaleza",
                question = "¿Cuál es el ave símbolo de Estados Unidos?",
                answers = listOf("Águila calva", "Cóndor", "Halcón peregrino", "Búho real"),
                correctIndex = 0,
                hint = "Aparece en el escudo nacional."
            ),
            TriviaQuestion(
                id = "725",
                category = "Naturaleza",
                question = "¿Qué animal tiene la picadura más dolorosa del mundo?",
                answers = listOf("Avispa cazadora de tarántulas", "Escorpión", "Abeja africana", "Serpiente coral"),
                correctIndex = 0,
                hint = "Vive en regiones tropicales de América."
            ),

            // 🏛️ Historia universal
            TriviaQuestion(
                id = "726",
                category = "Historia",
                question = "¿Quién fue el primer emperador romano?",
                answers = listOf("Augusto", "Julio César", "Nerón", "Trajano"),
                correctIndex = 0,
                hint = "Su nombre original era Octavio."
            ),
            TriviaQuestion(
                id = "727",
                category = "Historia",
                question = "¿En qué año cayó el muro de Berlín?",
                answers = listOf("1989", "1991", "1980", "1975"),
                correctIndex = 0,
                hint = "Marcó el fin de la Guerra Fría."
            ),
            TriviaQuestion(
                id = "728",
                category = "Historia",
                question = "¿Qué civilización construyó Machu Picchu?",
                answers = listOf("Inca", "Maya", "Azteca", "Olmeca"),
                correctIndex = 0,
                hint = "Su capital era Cuzco."
            ),
            TriviaQuestion(
                id = "729",
                category = "Historia",
                question = "¿En qué país nació Simón Bolívar?",
                answers = listOf("Venezuela", "Colombia", "Ecuador", "Perú"),
                correctIndex = 0,
                hint = "Es conocido como 'El Libertador'."
            ),
            TriviaQuestion(
                id = "730",
                category = "Historia",
                question = "¿Quién descubrió la penicilina?",
                answers = listOf("Alexander Fleming", "Louis Pasteur", "Marie Curie", "Isaac Newton"),
                correctIndex = 0,
                hint = "Lo hizo por accidente al observar un hongo."
            ),
            // 🌌 Universo y astronomía
            TriviaQuestion(
                id = "801",
                category = "Universo",
                question = "¿Cuál es la estrella más cercana a la Tierra después del Sol?",
                answers = listOf("Próxima Centauri", "Sirius", "Betelgeuse", "Vega"),
                correctIndex = 0,
                hint = "Está a unos 4,2 años luz de distancia."
            ),
            TriviaQuestion(
                id = "802",
                category = "Universo",
                question = "¿Qué planeta tiene un día más largo que su año?",
                answers = listOf("Venus", "Mercurio", "Marte", "Urano"),
                correctIndex = 0,
                hint = "Gira muy lento sobre su eje y su atmósfera es densa."
            ),
            TriviaQuestion(
                id = "803",
                category = "Universo",
                question = "¿Cómo se llama la galaxia en la que vivimos?",
                answers = listOf("Vía Láctea", "Andrómeda", "Sagitario A", "Centaurus A"),
                correctIndex = 0,
                hint = "Su nombre está relacionado con la leche."
            ),
            TriviaQuestion(
                id = "804",
                category = "Universo",
                question = "¿Qué planeta es conocido por su color azul intenso?",
                answers = listOf("Neptuno", "Urano", "Tierra", "Saturno"),
                correctIndex = 0,
                hint = "Su color se debe al metano en su atmósfera."
            ),
            TriviaQuestion(
                id = "805",
                category = "Universo",
                question = "¿Qué nombre recibe el fenómeno por el cual el universo se expande?",
                answers = listOf("Big Bang", "Entropía", "Gravitación", "Colapso estelar"),
                correctIndex = 0,
                hint = "Es también el nombre de la teoría sobre su origen."
            ),

            // ⚽ Fútbol y deportes populares
            TriviaQuestion(
                id = "806",
                category = "Deportes",
                question = "¿Qué selección ganó la Copa Mundial de la FIFA 2022?",
                answers = listOf("Argentina", "Francia", "Croacia", "Brasil"),
                correctIndex = 0,
                hint = "Su capitán fue Lionel Messi."
            ),
            TriviaQuestion(
                id = "807",
                category = "Deportes",
                question = "¿En qué país nació Neymar Jr.?",
                answers = listOf("Brasil", "España", "Portugal", "México"),
                correctIndex = 0,
                hint = "También es el país de Pelé y Ronaldinho."
            ),
            TriviaQuestion(
                id = "808",
                category = "Deportes",
                question = "¿Cuántos jugadores hay en un equipo de fútbol dentro del campo?",
                answers = listOf("11", "10", "12", "9"),
                correctIndex = 0,
                hint = "Incluye al arquero."
            ),
            TriviaQuestion(
                id = "809",
                category = "Deportes",
                question = "¿Qué país fue sede del Mundial de 2014?",
                answers = listOf("Brasil", "Alemania", "Sudáfrica", "Rusia"),
                correctIndex = 0,
                hint = "Fue recordado por la goleada 7-1."
            ),
            TriviaQuestion(
                id = "810",
                category = "Deportes",
                question = "¿Qué futbolista es conocido como 'El Fenómeno'?",
                answers = listOf("Ronaldo Nazário", "Ronaldinho", "Romário", "Pelé"),
                correctIndex = 0,
                hint = "Jugó para Brasil y el Real Madrid."
            ),

            // 🧬 Ciencia, salud y descubrimientos
            TriviaQuestion(
                id = "811",
                category = "Ciencia",
                question = "¿Qué tipo de sangre se considera donante universal?",
                answers = listOf("O negativo", "AB positivo", "A positivo", "B negativo"),
                correctIndex = 0,
                hint = "Puede donar a todos los grupos sanguíneos."
            ),
            TriviaQuestion(
                id = "812",
                category = "Ciencia",
                question = "¿Qué gas exhalamos al respirar?",
                answers = listOf("Dióxido de carbono", "Oxígeno", "Nitrógeno", "Hidrógeno"),
                correctIndex = 0,
                hint = "Los árboles lo absorben durante la fotosíntesis."
            ),
            TriviaQuestion(
                id = "813",
                category = "Ciencia",
                question = "¿Cuál es el planeta más caliente del sistema solar?",
                answers = listOf("Venus", "Mercurio", "Júpiter", "Marte"),
                correctIndex = 0,
                hint = "Su atmósfera densa atrapa el calor."
            ),
            TriviaQuestion(
                id = "814",
                category = "Ciencia",
                question = "¿Qué científico descubrió la gravedad al observar una manzana caer?",
                answers = listOf("Isaac Newton", "Albert Einstein", "Galileo Galilei", "Niels Bohr"),
                correctIndex = 0,
                hint = "Vivió en el siglo XVII."
            ),
            TriviaQuestion(
                id = "815",
                category = "Ciencia",
                question = "¿Cuál es el proceso por el cual las plantas producen su alimento?",
                answers = listOf("Fotosíntesis", "Respiración", "Germinación", "Fermentación"),
                correctIndex = 0,
                hint = "Ocurre en presencia de luz solar."
            ),

            // 📜 Historia contemporánea y política
            TriviaQuestion(
                id = "816",
                category = "Historia",
                question = "¿Quién fue el líder de la Revolución Cubana?",
                answers = listOf("Fidel Castro", "Che Guevara", "Raúl Castro", "Hugo Chávez"),
                correctIndex = 0,
                hint = "Gobernó la isla por más de 40 años."
            ),
            TriviaQuestion(
                id = "817",
                category = "Historia",
                question = "¿Qué evento histórico ocurrió el 11 de septiembre de 2001?",
                answers = listOf("Los atentados a las Torres Gemelas", "La crisis de 2008", "El tsunami de Asia", "El asesinato de Bin Laden"),
                correctIndex = 0,
                hint = "Cambió la política mundial."
            ),
            TriviaQuestion(
                id = "818",
                category = "Historia",
                question = "¿Quién fue Nelson Mandela?",
                answers = listOf("Líder sudafricano contra el apartheid", "Presidente de Nigeria", "Poeta africano", "Activista egipcio"),
                correctIndex = 0,
                hint = "Pasó 27 años en prisión."
            ),
            TriviaQuestion(
                id = "819",
                category = "Historia",
                question = "¿Qué imperio construyó la Gran Muralla China?",
                answers = listOf("Imperio Qin", "Imperio Ming", "Imperio Han", "Imperio Tang"),
                correctIndex = 0,
                hint = "Su primer emperador fue Qin Shi Huang."
            ),
            TriviaQuestion(
                id = "820",
                category = "Historia",
                question = "¿Quién fue el primer presidente de los Estados Unidos?",
                answers = listOf("George Washington", "Thomas Jefferson", "Abraham Lincoln", "John Adams"),
                correctIndex = 0,
                hint = "Su rostro aparece en el billete de un dólar."
            ),

            // 🎞️ Cine y televisión popular
            TriviaQuestion(
                id = "821",
                category = "Cine",
                question = "¿En qué película de Pixar los juguetes cobran vida?",
                answers = listOf("Toy Story", "Cars", "Los Increíbles", "Intensamente"),
                correctIndex = 0,
                hint = "El protagonista es Woody."
            ),
            TriviaQuestion(
                id = "822",
                category = "Cine",
                question = "¿Qué actor interpretó a Wolverine en las películas de X-Men?",
                answers = listOf("Hugh Jackman", "Robert Downey Jr.", "Chris Evans", "Tom Hardy"),
                correctIndex = 0,
                hint = "Es australiano y también canta."
            ),
            TriviaQuestion(
                id = "823",
                category = "Cine",
                question = "¿Cómo se llama el anillo central de poder en 'El Señor de los Anillos'?",
                answers = listOf("El Anillo Único", "El Anillo Dorado", "El Anillo del Mal", "El Anillo del Tiempo"),
                correctIndex = 0,
                hint = "Solo puede ser destruido en el Monte del Destino."
            ),
            TriviaQuestion(
                id = "824",
                category = "Cine",
                question = "¿Qué película cuenta la historia de un payaso llamado Pennywise?",
                answers = listOf("It", "El Aro", "El Conjuro", "Annabelle"),
                correctIndex = 0,
                hint = "Está basada en una novela de Stephen King."
            ),
            TriviaQuestion(
                id = "825",
                category = "Cine",
                question = "¿Qué actor protagoniza la saga de 'Misión Imposible'?",
                answers = listOf("Tom Cruise", "Matt Damon", "Keanu Reeves", "Leonardo DiCaprio"),
                correctIndex = 0,
                hint = "También interpretó a Maverick en 'Top Gun'."
            ),

            // 🌎 Geografía del mundo
            TriviaQuestion(
                id = "826",
                category = "Geografía",
                question = "¿Cuál es la capital de Canadá?",
                answers = listOf("Ottawa", "Toronto", "Vancouver", "Montreal"),
                correctIndex = 0,
                hint = "Se encuentra en la provincia de Ontario."
            ),
            TriviaQuestion(
                id = "827",
                category = "Geografía",
                question = "¿Qué país tiene forma de bota?",
                answers = listOf("Italia", "Grecia", "España", "Portugal"),
                correctIndex = 0,
                hint = "Su capital es Roma."
            ),
            TriviaQuestion(
                id = "828",
                category = "Geografía",
                question = "¿Qué continente no tiene desiertos?",
                answers = listOf("Europa", "Oceanía", "América", "África"),
                correctIndex = 0,
                hint = "Es el segundo más pequeño."
            ),
            TriviaQuestion(
                id = "829",
                category = "Geografía",
                question = "¿Qué océano es el más grande del planeta?",
                answers = listOf("Pacífico", "Atlántico", "Índico", "Ártico"),
                correctIndex = 0,
                hint = "Cubre más de un tercio de la superficie terrestre."
            ),
            TriviaQuestion(
                id = "830",
                category = "Geografía",
                question = "¿Cuál es el país más poblado del mundo en 2024?",
                answers = listOf("India", "China", "Estados Unidos", "Indonesia"),
                correctIndex = 0,
                hint = "Recientemente superó a China."
            ),

            // 💻 Tecnología y curiosidades modernas
            TriviaQuestion(
                id = "831",
                category = "Tecnología",
                question = "¿Qué empresa creó el sistema operativo Android?",
                answers = listOf("Google", "Apple", "Microsoft", "Samsung"),
                correctIndex = 0,
                hint = "También es dueña de YouTube."
            ),
            TriviaQuestion(
                id = "832",
                category = "Tecnología",
                question = "¿Qué significa la 'i' en 'iPhone'?",
                answers = listOf("Internet", "Inteligente", "Interfaz", "Identidad"),
                correctIndex = 0,
                hint = "Hace referencia a la conexión en línea."
            ),
            TriviaQuestion(
                id = "833",
                category = "Tecnología",
                question = "¿Cuál fue la primera red social popular de Internet?",
                answers = listOf("MySpace", "Facebook", "Hi5", "Orkut"),
                correctIndex = 0,
                hint = "Dominó antes de la llegada de Facebook."
            ),
            TriviaQuestion(
                id = "834",
                category = "Tecnología",
                question = "¿Qué lenguaje de programación usa principalmente Android?",
                answers = listOf("Kotlin", "Swift", "Python", "Ruby"),
                correctIndex = 0,
                hint = "Es el lenguaje oficial desde 2019."
            ),
            TriviaQuestion(
                id = "835",
                category = "Tecnología",
                question = "¿Cuál es la red social más usada del mundo en 2024?",
                answers = listOf("TikTok", "Instagram", "Facebook", "YouTube"),
                correctIndex = 3,
                hint = "Se basa en videos, pero no es TikTok."
            ),
            // 📖 Biblia y religión
            TriviaQuestion(
                id = "901",
                category = "Biblia",
                question = "¿Quién fue tragado por un gran pez según la Biblia?",
                answers = listOf("Jonás", "Moisés", "David", "Elías"),
                correctIndex = 0,
                hint = "Intentó huir de la misión que Dios le dio."
            ),
            TriviaQuestion(
                id = "902",
                category = "Biblia",
                question = "¿Qué mujer fue convertida en estatua de sal por mirar atrás?",
                answers = listOf("La esposa de Lot", "Sara", "Rebeca", "Débora"),
                correctIndex = 0,
                hint = "Sucedió durante la destrucción de Sodoma."
            ),
            TriviaQuestion(
                id = "903",
                category = "Biblia",
                question = "¿Quién fue el primer rey de Israel?",
                answers = listOf("Saúl", "David", "Salomón", "Samuel"),
                correctIndex = 0,
                hint = "Fue ungido por el profeta Samuel."
            ),
            TriviaQuestion(
                id = "904",
                category = "Biblia",
                question = "¿Qué apóstol negó a Jesús tres veces antes del canto del gallo?",
                answers = listOf("Pedro", "Juan", "Santiago", "Judas"),
                correctIndex = 0,
                hint = "Luego lloró amargamente por su acción."
            ),
            TriviaQuestion(
                id = "905",
                category = "Biblia",
                question = "¿Dónde nació Jesús según el Evangelio?",
                answers = listOf("Belén", "Nazaret", "Jerusalén", "Egipto"),
                correctIndex = 0,
                hint = "Un pesebre fue su cuna."
            ),

            // 🌎 Cultura y curiosidades del mundo
            TriviaQuestion(
                id = "906",
                category = "Cultura General",
                question = "¿En qué país se originó el tango?",
                answers = listOf("Argentina", "Uruguay", "Chile", "España"),
                correctIndex = 0,
                hint = "Nació en el Río de la Plata."
            ),
            TriviaQuestion(
                id = "907",
                category = "Cultura General",
                question = "¿Qué ciudad es conocida como 'la ciudad que nunca duerme'?",
                answers = listOf("Nueva York", "Tokio", "Londres", "Madrid"),
                correctIndex = 0,
                hint = "También es llamada 'La Gran Manzana'."
            ),
            TriviaQuestion(
                id = "908",
                category = "Cultura General",
                question = "¿Qué bebida es típica del Cono Sur de América?",
                answers = listOf("Mate", "Té verde", "Café turco", "Chocolate caliente"),
                correctIndex = 0,
                hint = "Se toma con bombilla."
            ),
            TriviaQuestion(
                id = "909",
                category = "Cultura General",
                question = "¿Qué país es famoso por la samba y el carnaval de Río?",
                answers = listOf("Brasil", "Colombia", "México", "Cuba"),
                correctIndex = 0,
                hint = "Su idioma oficial es el portugués."
            ),
            TriviaQuestion(
                id = "910",
                category = "Cultura General",
                question = "¿Qué animal representa al Perú en muchas culturas andinas?",
                answers = listOf("Llama", "Cóndor", "Puma", "Alpaca"),
                correctIndex = 1,
                hint = "Es un ave sagrada de los Andes."
            ),

            // 🌱 Medio ambiente y naturaleza
            TriviaQuestion(
                id = "911",
                category = "Naturaleza",
                question = "¿Cuál es el bosque tropical más grande del mundo?",
                answers = listOf("Amazonas", "Congo", "Borneo", "Taiga"),
                correctIndex = 0,
                hint = "Se extiende por varios países sudamericanos."
            ),
            TriviaQuestion(
                id = "912",
                category = "Naturaleza",
                question = "¿Cuál es el metal más ligero de la Tierra?",
                answers = listOf("Litio", "Aluminio", "Sodio", "Magnesio"),
                correctIndex = 0,
                hint = "Se usa en baterías recargables."
            ),
            TriviaQuestion(
                id = "913",
                category = "Naturaleza",
                question = "¿Qué gas es esencial para la respiración humana?",
                answers = listOf("Oxígeno", "Nitrógeno", "Hidrógeno", "Helio"),
                correctIndex = 0,
                hint = "Representa el 21% del aire."
            ),
            TriviaQuestion(
                id = "914",
                category = "Naturaleza",
                question = "¿Qué animal es conocido por su capacidad de cambiar de color?",
                answers = listOf("Camaleón", "Pulpo", "Rana", "Lagartija"),
                correctIndex = 0,
                hint = "Su habilidad se debe a células llamadas cromatóforos."
            ),
            TriviaQuestion(
                id = "915",
                category = "Naturaleza",
                question = "¿Qué océano baña las costas de Chile y Perú?",
                answers = listOf("Pacífico", "Atlántico", "Índico", "Ártico"),
                correctIndex = 0,
                hint = "Es el más extenso del planeta."
            ),

            // 🎬 Cine moderno y televisión
            TriviaQuestion(
                id = "916",
                category = "Cine",
                question = "¿Qué película animada presenta a una niña llamada Elsa?",
                answers = listOf("Frozen", "Valiente", "Encantada", "Rapunzel"),
                correctIndex = 0,
                hint = "Su canción más famosa es 'Libre Soy'."
            ),
            TriviaQuestion(
                id = "917",
                category = "Cine",
                question = "¿Qué actor interpreta a Tony Stark en el Universo Marvel?",
                answers = listOf("Robert Downey Jr.", "Chris Hemsworth", "Mark Ruffalo", "Tom Holland"),
                correctIndex = 0,
                hint = "Su personaje es Iron Man."
            ),
            TriviaQuestion(
                id = "918",
                category = "Cine",
                question = "¿Qué película ganó el Óscar a mejor película en 2020?",
                answers = listOf("Parásitos", "Joker", "1917", "Jojo Rabbit"),
                correctIndex = 0,
                hint = "Fue una producción surcoreana."
            ),
            TriviaQuestion(
                id = "919",
                category = "Cine",
                question = "¿Qué película presenta a un hombre atrapado en un bucle temporal?",
                answers = listOf("Hechizo del tiempo", "Origen", "Tenet", "Fragmentado"),
                correctIndex = 0,
                hint = "Su título original es 'Groundhog Day'."
            ),
            TriviaQuestion(
                id = "920",
                category = "Cine",
                question = "¿Qué actriz protagoniza 'Mujer Maravilla'?",
                answers = listOf("Gal Gadot", "Scarlett Johansson", "Brie Larson", "Anne Hathaway"),
                correctIndex = 0,
                hint = "Es originaria de Israel."
            ),

            // 🧠 Lógica, acertijos y conocimiento general
            TriviaQuestion(
                id = "921",
                category = "Lógica",
                question = "Si cinco máquinas hacen cinco productos en cinco minutos, ¿cuánto tardan 100 máquinas?",
                answers = listOf("Cinco minutos", "Cien minutos", "Cincuenta minutos", "Un minuto"),
                correctIndex = 0,
                hint = "Todas trabajan al mismo tiempo."
            ),
            TriviaQuestion(
                id = "922",
                category = "Lógica",
                question = "¿Qué palabra en español lleva cinco vocales distintas?",
                answers = listOf("Murciélago", "Educación", "Euforia", "Aventura"),
                correctIndex = 0,
                hint = "Es un animal nocturno."
            ),
            TriviaQuestion(
                id = "923",
                category = "Lógica",
                question = "¿Cuántos meses tienen 28 días?",
                answers = listOf("Todos", "Uno", "Dos", "Seis"),
                correctIndex = 0,
                hint = "Piensa bien, no es solo febrero."
            ),
            TriviaQuestion(
                id = "924",
                category = "Lógica",
                question = "Si un tren sale a las 8:00 y llega a las 12:00, ¿cuánto dura el viaje?",
                answers = listOf("Cuatro horas", "Tres horas", "Cinco horas", "Depende del huso horario"),
                correctIndex = 0,
                hint = "No cambió de zona horaria."
            ),
            TriviaQuestion(
                id = "925",
                category = "Lógica",
                question = "¿Qué número falta en la secuencia 2, 4, 8, 16, ...?",
                answers = listOf("32", "20", "24", "28"),
                correctIndex = 0,
                hint = "Cada número se multiplica por 2."
            ),

            // 🌍 Geografía avanzada y cultura global
            TriviaQuestion(
                id = "926",
                category = "Geografía",
                question = "¿Cuál es el país más grande del mundo por superficie?",
                answers = listOf("Rusia", "Canadá", "China", "Estados Unidos"),
                correctIndex = 0,
                hint = "Su capital es Moscú."
            ),
            TriviaQuestion(
                id = "927",
                category = "Geografía",
                question = "¿Cuál es el país más pequeño del mundo?",
                answers = listOf("Ciudad del Vaticano", "Mónaco", "Liechtenstein", "San Marino"),
                correctIndex = 0,
                hint = "Está dentro de Roma."
            ),
            TriviaQuestion(
                id = "928",
                category = "Geografía",
                question = "¿En qué continente está Egipto?",
                answers = listOf("África", "Asia", "Europa", "Oceanía"),
                correctIndex = 0,
                hint = "El río Nilo lo atraviesa."
            ),
            TriviaQuestion(
                id = "929",
                category = "Geografía",
                question = "¿Cuál es el lago más profundo del mundo?",
                answers = listOf("Baikal", "Titicaca", "Victoria", "Tanganyika"),
                correctIndex = 0,
                hint = "Está en Siberia."
            ),
            TriviaQuestion(
                id = "930",
                category = "Geografía",
                question = "¿Qué país tiene más islas en el mundo?",
                answers = listOf("Suecia", "Filipinas", "Indonesia", "Japón"),
                correctIndex = 0,
                hint = "Sorprendentemente, está en Europa."
            ),

            // 📚 Historia y figuras relevantes
            TriviaQuestion(
                id = "931",
                category = "Historia",
                question = "¿Quién pintó 'La Última Cena'?",
                answers = listOf("Leonardo da Vinci", "Miguel Ángel", "Rafael", "Caravaggio"),
                correctIndex = 0,
                hint = "También fue inventor y científico."
            ),
            TriviaQuestion(
                id = "932",
                category = "Historia",
                question = "¿En qué año terminó la Segunda Guerra Mundial?",
                answers = listOf("1945", "1939", "1950", "1942"),
                correctIndex = 0,
                hint = "El mismo año en que se lanzaron bombas atómicas."
            ),
            TriviaQuestion(
                id = "933",
                category = "Historia",
                question = "¿Quién descubrió América?",
                answers = listOf("Cristóbal Colón", "Amerigo Vespucci", "Fernando de Magallanes", "Vasco da Gama"),
                correctIndex = 0,
                hint = "Lo hizo en 1492."
            ),
            TriviaQuestion(
                id = "934",
                category = "Historia",
                question = "¿Qué civilización construyó Machu Picchu?",
                answers = listOf("Inca", "Maya", "Azteca", "Olmeca"),
                correctIndex = 0,
                hint = "Se encuentra en el Perú."
            ),
            TriviaQuestion(
                id = "935",
                category = "Historia",
                question = "¿Quién fue el primer hombre en pisar la Luna?",
                answers = listOf("Neil Armstrong", "Buzz Aldrin", "Yuri Gagarin", "Alan Shepard"),
                correctIndex = 0,
                hint = "Dijo: 'Un pequeño paso para el hombre...'"
            ),

            // 🎤 Música y cultura pop
            TriviaQuestion(
                id = "936",
                category = "Música",
                question = "¿Qué banda británica creó la canción 'Bohemian Rhapsody'?",
                answers = listOf("Queen", "The Beatles", "Pink Floyd", "Coldplay"),
                correctIndex = 0,
                hint = "Su vocalista fue Freddie Mercury."
            ),
            TriviaQuestion(
                id = "937",
                category = "Música",
                question = "¿Qué cantante latina es conocida como 'La Reina del Tex-Mex'?",
                answers = listOf("Selena Quintanilla", "Shakira", "Gloria Estefan", "Thalía"),
                correctIndex = 0,
                hint = "Fue asesinada en 1995."
            ),
            TriviaQuestion(
                id = "938",
                category = "Música",
                question = "¿Qué grupo interpretó 'Hotel California'?",
                answers = listOf("Eagles", "The Rolling Stones", "The Doors", "Journey"),
                correctIndex = 0,
                hint = "Es una banda estadounidense de los 70."
            ),
            TriviaQuestion(
                id = "939",
                category = "Música",
                question = "¿Quién es el 'Rey del Pop'?",
                answers = listOf("Michael Jackson", "Elvis Presley", "Prince", "Bruno Mars"),
                correctIndex = 0,
                hint = "Su álbum 'Thriller' rompió récords."
            ),
            TriviaQuestion(
                id = "940",
                category = "Música",
                question = "¿Qué cantante colombiano interpreta 'La Bicicleta' junto a Shakira?",
                answers = listOf("Carlos Vives", "Maluma", "Juanes", "Sebastián Yatra"),
                correctIndex = 0,
                hint = "También canta vallenato moderno."
            )











        )

        // Barajamos también las posiciones correctas de forma aleatoria
        return preguntas.map { pregunta ->
            val respuestas = pregunta.answers.shuffled()
            val nuevoIndex = respuestas.indexOf(pregunta.answers[pregunta.correctIndex])
            pregunta.copy(answers = respuestas, correctIndex = nuevoIndex)
        }.shuffled()
    }
}
