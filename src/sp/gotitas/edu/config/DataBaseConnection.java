/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp.gotitas.edu.config;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
    
    private static Connection connection = null;
    
   
    private static final String URL = "jdbc:mysql://localhost:3306/tu_base_de_datos";
    private static final String USER = "root";
    private static final String PASSWORD = "tu_contraseña";


    private DataBaseConnection() {}
    

    public static Connection SQLConnection() throws SQLException {
      
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                System.err.println("Error al conectar a la Base de Datos: " + e.getMessage());
                throw e;
            }
        }
        return connection;
    }
}




















/*
ladies r trading  some bottles of bubbles
girls in the schemes who like getting in trouble
wasting the money and ATM machines
Those are some of my favorite things
When they tell me that i shouldn't be savage
And for me all the money is no problem
Hey, don't worry we already got them

My neck is fuzzy
My head is fizzy
She likes my hair
She thanks, just got her
I see it, I got it
I want it, I got it

I see it, I got it
I want it, I got it (Hmmm)
I see it, I got it
I want it, I got it
She likes my hair
She thanks, just got her
II see it, I want it
I want it, I got

I see you calling my number
if ain't a party then wrong number
black card is my business card
(i forgor it :c)
I don't need to brag
puttin da money in the bag
When they see my ass
they got me, thay ayo

Wearing all  those glitter boots
Killing da noon
Nevermind i got a juice
tellin me i hate jews
Look at my neck
Look at name
and all you think is paying respect
remember my power when im at the place
if we want it then it's what we get
*/