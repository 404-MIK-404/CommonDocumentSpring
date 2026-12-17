package com.mik.common.documents.excel.facade;

import com.mik.common.documents.excel.factory.DocumentExcelContextFactory;
import com.mik.common.documents.excel.model.configuration.DocumentExcelConfiguration;
import com.mik.common.documents.excel.model.render.RenderContext;
import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import com.mik.common.documents.excel.service.DocumentExcelAnnotationService;
import com.mik.common.documents.excel.service.DocumentExcelRenderService;
import com.mik.common.documents.exceptions.exception.DocumentException;
import com.mik.common.documents.exceptions.runtime.DocumentRuntimeException;
import com.mik.common.documents.shared.facade.DocumentFacade;
import com.mik.common.documents.shared.model.DocumentConfiguration;
import com.mik.common.documents.shared.model.FileExport;
import com.mik.common.documents.shared.model.TableTypedList;
import com.mik.common.documents.util.DocumentReflectionUtils;
import lombok.AllArgsConstructor;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

@Component
@AllArgsConstructor
public class DocumentExcelFacade implements DocumentFacade<DocumentExcelConfiguration> {

    private final DocumentExcelAnnotationService service;

    private final DocumentExcelContextFactory factory;

    private final DocumentExcelRenderService renderService;

    //private final ExcelWorkbookStage workbookStage;

    //private final WorkbookPipeline workbookPipeline;

    //private final SheetPipeline sheetPipeline;

    @Override
    public FileExport loadTo(InputStream file, DocumentConfiguration configuration) {
        try {
            String fileName = configuration.getFileName();
            byte[] fileBytes = IOUtils.toByteArray(file);
            return new FileExport(fileName, fileBytes);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public FileExport exportTo(InputStream file, DocumentConfiguration configuration) {
        //ExcelExportContext context = factory.createExportContext(configuration);
        //List<List<?>> values = configuration.getValues();
        List<TableTypedList<?>> tables = configuration.getTableTypes();
        Map<String, Object> properties = configuration.getProperties();
        try (Workbook workbook = WorkbookFactory.create(file)) {
            workbook.setMissingCellPolicy(Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
            Map<String, ExcelTableDefinition> tableDefinitions = service.buildExcelStructureDefinition(tables);
            int numberOfSheets = workbook.getNumberOfSheets();
            for (int i = 0; i < numberOfSheets; i++) {
                Sheet sheet = workbook.getSheetAt(i);
                List<Row> rows = DocumentReflectionUtils.stream(sheet).toList();
                RenderContext context = new RenderContext(workbook, sheet, rows, tableDefinitions, properties);
                renderService.buildRender(context);
            }
            //WorkbookRenderContext context = new WorkbookRenderContext(workbook, tableDefinitions);

            //DocumentReflectionUtils.stream()


            /*
            List<Row> rows = workbookPipeline.process(workbook).stream()
                    .flatMap(sheet -> sheetPipeline.process(sheet).stream())
                    .toList();


             */

            //buildMetadata(context);

            //workbookStage.process(workbook, context);
            workbook.setForceFormulaRecalculation(true);
            //addSheetsNames(configuration,null, workbook);
            //return buildFileExport(configuration.getFileName(),workbook);
            return null;
        } catch (IOException ex) {
            throw new DocumentRuntimeException(ex);
        }
    }

    @Override
    public FileExport toExport(InputStream file, DocumentExcelConfiguration configuration) throws DocumentException {
        //ExcelExportContext context = factory.createExportContext(configuration);
        try (Workbook workbook = WorkbookFactory.create(file)) {
            //workbook.setMissingCellPolicy(Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
            //buildMetadata(context);
            //workbookStage.process(workbook, context);
            //workbook.setForceFormulaRecalculation(true);
            //addSheetsNames(configuration, null,workbook);
            //return buildFileExport(configuration.getFileName(),workbook);
            return null;
        } catch (IOException ex) {
            throw new DocumentRuntimeException(ex);
        }
    }

    /*
    private void buildMetadata(ExcelExportContext context) {
        documentExcelAnnotationService.processTableAnnotations(context);
        documentExcelAnnotationService.processColumnAnnotations(context);
        documentExcelAnnotationService.processColumnGroupAnnotations(context);
    }

    private FileExport buildFileExport(String exportFileName, Workbook workbook) throws IOException {
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            workbook.write(byteArrayOutputStream);
            return FileExport.builder()
                             .name(exportFileName)
                             .resource(byteArrayOutputStream.toByteArray())
                             .build();
        }
    }

     */

    /*
    public void mergeDynamicReport(InputStream file, Workbook mainWorkbook, DocumentConfiguration configuration) {
        ExcelExportContext context = factory.createExportContext(configuration);
        try (Workbook workbook = WorkbookFactory.create(file)) {
            workbook.setMissingCellPolicy(Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
            buildMetadata(context);
            workbookStage.process(workbook, context);
            workbook.setForceFormulaRecalculation(true);
            addSheetsNames(configuration,workbook,mainWorkbook);
            buildFileExport(configuration.getFileName(), workbook);
        } catch (IOException ex) {
            throw new DocumentRuntimeException(ex);
        }
    }

     */

    /*
    private void addSheetsNames(DocumentConfiguration configuration,Workbook workbookSource ,Workbook workbookTarget) {
        if (Objects.isNull(workbookSource) || Objects.isNull(workbookTarget)) return;
        List<String> workbookNames = configuration.getWorkbookNames();
        int minIndex = Math.min(workbookNames.size(),workbookSource.getNumberOfSheets());
        for (int i = 0; i < minIndex; i++) {
            Sheet sheet = workbookSource.getSheetAt(i);
            String sheetName = workbookNames.get(i);
            ExcelSheetUtils.copySheet(sheet,workbookTarget,sheetName);
        }
    }

     */

}
