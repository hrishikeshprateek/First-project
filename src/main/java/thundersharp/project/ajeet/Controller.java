package thundersharp.project.ajeet;

import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

    private Data data;
    //Load data : Load data to server's memory POST( /load)
    //Calculate : calculate the values GET ( /calculate)

    @PostMapping("/load")
    public String loadData(@RequestHeader String auth, @RequestBody Data data){
        if(auth.equals("abc")){
            this.data = data;
            return "Data loaded";
        }else return "Invalid credentials";

    }

    @GetMapping("/calculate")
    public String calculate(@RequestParam String operation){
        if(operation.equals("a")){
            return "Answer is : "+(data.getNumber1()+data.getNumber2());
        }else if(operation.equals("s")){
            return "Answer is : "+(data.getNumber1() - data.getNumber2());
        }else {
            return "Invalid operation";
        }

    }

}
