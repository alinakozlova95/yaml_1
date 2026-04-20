/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import org.yaml.snakeyaml.Yaml;
import model.Person;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author alina
 */
public class YamlDataLoader implements DataLoader {

    @Override
    public List<Person> loadPeople(String filePath) throws Exception {
        Yaml yaml = new Yaml();
        
        try (InputStream in = new FileInputStream(filePath)) {
            Map<String, List<Map<String, String>>> data = yaml.load(in);
            List<Map<String, String>> peopleData = data.get("people");
            
            List<Person> people = new ArrayList<>();
            for (Map<String, String> personMap : peopleData) {
                Person person = new Person();
                person.setFirstName(personMap.get("firstName"));
                person.setLastName(personMap.get("lastName"));
                person.setMiddleName(personMap.get("middleName"));
                person.setDanceStyle(personMap.get("danceStyle"));
                people.add(person);
            }
            
            return people;
        }
    }
}
    
    
