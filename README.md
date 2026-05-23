# Conectando em uma API EXTERNA com o FeignClient

Benefícios
você não precisa montar o corpo de requisição verboso para acessar a API
Padroniza, converte a API em uma service do back-end


# Sem o FeignClient
````
@RestController
public class FreteController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/calcular-frete")
    public CalculoFreteResponseDto calcularFrete(@RequestBody CalculoFreteRequestDto request) {
        String url = "https://6a0f6452d2a9857070353ab7.mockapi.io/api/v1/fretes";

        ResponseEntity<CalculoFreteResponseDto> response =
                restTemplate.postForEntity(url, request, CalculoFreteResponseDto.class);

        return response.getBody();
    }
}
````

# Com o FeignClient 
``
ResponseEntity<CalculoFreteResponseDto> freteResponse=calculoFreteClient
.calcularFrete(pedidoRequest);
``
# Api externa
Faker.js cria dados aleatórios

![img.png](img.png)
![img_1.png](img_1.png)

# Agendamento de tarefas(triggers)
````
@Scheduled(fixedRate = 3000)//a cada 3 segundos
@Scheduled(cron = "*/1 * * * *")//a cada 1 minuto
// https://crontab.guru/
public void agendamento(){
    System.out.println("a cada 1 minuto");
}

````
