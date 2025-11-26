package br.com.devbank.models;

    public record CurrencyDTO(String baseCode, String targetCode, double conversionRate, double conversionResult) {
}
