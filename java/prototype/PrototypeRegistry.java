import java.util.HashMap;
import java.util.Map;

public class PrototypeRegistry {

    private Map<String, Prototype> prototypes = new HashMap<>();

    public void register(String key, Prototype prototype) {
        prototypes.put(key, prototype);
    }

    public Prototype get(String key) {
        return prototypes.get(key).clone();
    }
}
