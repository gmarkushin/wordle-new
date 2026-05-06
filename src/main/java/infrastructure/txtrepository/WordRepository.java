package infrastructure.txtrepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Random;

@Component
public class WordRepository implements domain.service.WordRepository {

    @Value("${path.dictsecretwordtxt}")
    private String dict_secret_path;
    private List<String> words;
    private List<String> dictWords;
    @Autowired
    private TxtRepository txtRepository;
    private Random random = new Random();

    @Value("${path.dicttxt}")
    private String dict_path;

    @PostConstruct
    public void init() {
        words = txtRepository.dictSecretWords(dict_secret_path);
        dictWords = txtRepository.dictSecretWords(dict_path);
    }

    public boolean wordExists(String word){
        return dictWords.contains(word);
    }

    public String getRandomWord() {

        System.out.println("woerd.size(): " + words.size());
        int index = random.nextInt(words.size());
        return words.get(index);
    }
}
