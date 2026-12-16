package com.fiscalapi.services;

import com.fiscalapi.abstractions.*;
import com.fiscalapi.common.FiscalApiSettings;
import com.fiscalapi.http.FiscalApiHttpClient;
import com.fiscalapi.http.OkHttpClientFactory;
import okhttp3.OkHttpClient;

public class FiscalApiClient implements IFiscalApiClient {

    private final IInvoiceService invoiceService;
    private final IProductService productService;
    private final IPersonService personService;
    private final IApiKeyService apiKeyService;
    private final ITaxFileService taxFileService;
    private final ICatalogService catalogService;
    private final IDownloadCatalogService downloadCatalogService;
    private final IDownloadRuleService downloadRuleService;
    private final IDownloadRequestService downloadRequestService;
    private final IStampService stampService;
    private final ISatValidationService satValidationService;
    private final IManifestService manifestService;
    private final ITicketService ticketService;
    private final IMeService meService;
    private final IReportRuleService reportRuleService;
    private final IReportService reportService;

    private FiscalApiClient(FiscalApiSettings settings) {
        validateSettings(settings);

        // http clients
        OkHttpClient okHttpClient = OkHttpClientFactory.createClient(settings);
        FiscalApiHttpClient httpClient = new FiscalApiHttpClient(okHttpClient, settings);

        // Inicializar servicios
        this.invoiceService = new InvoiceService(httpClient, settings);
        this.productService = new ProductService(httpClient, settings);
        this.personService = new PersonService(httpClient, settings);
        this.apiKeyService = new ApiKeyService(httpClient, settings);
        this.taxFileService = new TaxFileService(httpClient, settings);
        this.catalogService = new CatalogService(httpClient, settings);
        this.downloadCatalogService = new DownloadCatalogService(httpClient, settings);
        this.downloadRuleService = new DownloadRuleService(httpClient, settings);
        this.downloadRequestService = new DownloadRequestService(httpClient, settings);
        this.stampService = new StampService(httpClient, settings);
        this.satValidationService = new SatValidationService(httpClient, settings);
        this.manifestService = new ManifestService(httpClient, settings);
        this.ticketService = new TicketService(httpClient, settings);
        this.meService = new MeService(httpClient, settings);
        this.reportRuleService = new ReportRuleService(httpClient, settings);
        this.reportService = new ReportService(httpClient, settings);

        // ...
    }

    public static FiscalApiClient create(FiscalApiSettings settings) {
        return new FiscalApiClient(settings);
    }

    @Override
    public IInvoiceService getInvoiceService() {
        return invoiceService;
    }

    @Override
    public IProductService getProductService() {
        return productService;
    }

    @Override
    public IPersonService getPersonService() {
        return personService;
    }

    @Override
    public IApiKeyService getApiKeyService() {
        return apiKeyService;
    }

    @Override
    public ITaxFileService getTaxFileService() {
        return taxFileService;
    }

    @Override
    public ICatalogService getCatalogService() {
        return catalogService;
    }

    @Override
    public IDownloadCatalogService getDownloadCatalogService() {
        return downloadCatalogService;
    }

    @Override
    public IReportRuleService getReportRuleService() {
        return reportRuleService;
    }

    @Override
    public IReportService getReportService() {
        return reportService;
    }

    @Override
    public IDownloadRuleService getDownloadRuleService() {
        return downloadRuleService;
    }

    @Override
    public IDownloadRequestService getDownloadRequestService() {
        return downloadRequestService;
    }

    @Override
    public IStampService getStampService() {
        return stampService;
    }

    @Override
    public ISatValidationService getSatValidationService() {
        return satValidationService;
    }

    @Override
    public IManifestService getManifestService() {
        return manifestService;
    }

    @Override
    public ITicketService getTicketService() {
        return ticketService;
    }

    @Override
    public IMeService getMeService() {
        return meService;
    }
    // etc...

    private void validateSettings(FiscalApiSettings settings) {
        if (settings.getApiUrl() == null || settings.getApiUrl().isEmpty()) {
            throw new IllegalArgumentException("ApiUrl is required");
        }
        if (settings.getApiKey() == null || settings.getApiKey().isEmpty()) {
            throw new IllegalArgumentException("ApiKey is required");
        }
        if (settings.getTenant() == null || settings.getTenant().isEmpty()) {
            throw new IllegalArgumentException("Tenant is required");
        }
    }
}
