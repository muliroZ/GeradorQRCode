package com.qrcodegen;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class GeradorQRCode {
    private static final String API_URL = "https://api.qrserver.com/v1/create-qr-code/?size=150x150&format=png&data=";

    public static void main(String[] args) {
        System.out.println("=== Bem vindo(a) ao app *GeradorQRCode* ! ===");
        System.out.println("</> Coloque aqui os dados que deseja converter em um código QR (frases, links e etc.):");
        System.out.print("--> ");
        Scanner scanner = new Scanner(System.in);
        String dados = scanner.nextLine();

        System.out.print("\nDigite o nome do arquivo (nome do seu QR code): ");
        String nomeArquivo = scanner.nextLine();
        scanner.close();

        String caminho = String.format("./%s.png", nomeArquivo);

        gerarQrCode(dados, caminho);
    }

    public static void gerarQrCode(String data, String caminhoArquivo) {
        try {
            String dadosCodificados = URLEncoder.encode(data, StandardCharsets.UTF_8);

            System.out.println("Acessando a URL...\n");

            URI apiUrl = URI.create(API_URL + dadosCodificados);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(apiUrl)
                    .GET()
                    .build();

            Path destino = Paths.get(caminhoArquivo);
            HttpResponse<Path> response = client.send(request, HttpResponse.BodyHandlers.ofFile(destino));
            if (response.statusCode() == 200) {
                System.out.println("Arquivo salvo em: " + response.body());
            } else {
                System.out.println("A API retornou um erro.\nCódigo de status: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("Ocorreu um erro na comunicação de rede. Verifique sua conexão de internet.");
        }
    }
}