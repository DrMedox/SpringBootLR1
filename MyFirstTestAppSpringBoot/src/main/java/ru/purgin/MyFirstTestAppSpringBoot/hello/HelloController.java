package ru.purgin.MyFirstTestAppSpringBoot.hello;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private ArrayList<String> arrayList;
    private HashMap<Integer, String> hashMap;
    private int hashCounter = 0;
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name",
    defaultValue = "World") String name){
        return String.format("Hello %s!", name);
    }
    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam String s){
        if(arrayList==null){
            arrayList = new ArrayList<>();
        }
        arrayList.add(s);
        return "Элемент \"" + s +"\" добавлен в ArrayList.";
    }
    @GetMapping("/show-array")
    public List<String> showArrayList(){
        if(arrayList==null || arrayList.isEmpty()){
            return List.of("Список пуст");
        }
        return arrayList;
    }
    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam String s){
        if(hashMap==null){
            hashMap = new HashMap<>();
        }
        hashCounter++;
        hashMap.put(hashCounter,s);
        return "Элемент \"" + s +"\" добавлен в HashMap с ключом " + hashCounter;
    }
    @GetMapping("/show-map")
    public Map<Integer, String> showHashMap() {
        if (hashMap == null || hashMap.isEmpty()) {
            return Map.of(0, "Карта пуста");
        }
        return hashMap;
    }
    @GetMapping("/show-all-lenght")
    public String showAllLenght(){
        int numberOfElements = 0;
        if(arrayList!=null && !arrayList.isEmpty()){
            numberOfElements+=arrayList.size();
        }
        if(hashMap!=null && !hashMap.isEmpty()){
            numberOfElements+=hashMap.size();
        }
        return "Число всех элементов в ArrayList и HashMap " + numberOfElements;
    }

}
