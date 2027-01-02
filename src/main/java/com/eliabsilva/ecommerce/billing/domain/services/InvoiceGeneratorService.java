package com.eliabsilva.ecommerce.billing.domain.services;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.application.ports.input.GenerateInvoiceUseCase;
import com.eliabsilva.ecommerce.billing.domain.model.Order;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;


@Component
public class InvoiceGeneratorService implements GenerateInvoiceUseCase{

    private final Resource invoice;
    private final Resource logo;
    public InvoiceGeneratorService(@Value("classpath:reports/invoice.jrxml") Resource invoice,
  @Value("classpath:reports/logo.png") Resource logo) {
        this.invoice = invoice;
        this.logo = logo;
    }
    
    @Override
    public byte[] generate(Order order) {
       try(InputStream inputStream = this.invoice.getInputStream()) {

        Map<String, Object> params = new HashMap<>();
        params.put("NAME", order.client().name());
        params.put("CPF", order.client().cpf());
        params.put("STREET", order.client().street());
        params.put("HOUSE_NUMBER", order.client().houseNumber());
        params.put("DISTRICT", order.client().district());
        params.put("EMAIL", order.client().email());
        params.put("PHONE", order.client().phone());
        params.put("ORDER_DATE", order.date());
        params.put("ORDER_TOTAL", order.total());

        var dataSource = new JRBeanCollectionDataSource(order.itens());

        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);

        return JasperExportManager.exportReportToPdf(jasperPrint);
       }catch(FileNotFoundException e){
        e.printStackTrace();
         throw new RuntimeException();  
       }catch (Exception e) {
        e.printStackTrace();
         throw new RuntimeException();
       }
    }

}
