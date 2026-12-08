/**
 * --------------------------------------------------------------------------------------------------------------------
 * <copyright company="Aspose Pty Ltd">
 *   Copyright (c) Aspose Pty Ltd
 * </copyright>
 * <summary>
 *  Permission is hereby granted, free of charge, to any person obtaining a copy
 *  of this software and associated documentation files (the "Software"), to deal
 *  in the Software without restriction, including without limitation the rights
 *  to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 *  copies of the Software, and to permit persons to whom the Software is
 *  furnished to do so, subject to the following conditions:
 * 
 *  The above copyright notice and this permission notice shall be included in all
 *  copies or substantial portions of the Software.
 * 
 *  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 *  IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 *  FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 *  AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 *  LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 *  OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 *  SOFTWARE.
 * </summary>
 * --------------------------------------------------------------------------------------------------------------------
 */

package com.groupdocs.cloud.conversion.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.groupdocs.cloud.conversion.client.ApiException;
import com.groupdocs.cloud.conversion.client.JSON;
import com.groupdocs.cloud.conversion.model.*;
import com.groupdocs.cloud.conversion.model.requests.*;

import org.junit.Test;

/**
 * Options added in GroupDocs.Conversion Cloud v26.12
 */
public class NewOptionsApiTests extends BaseApiTest {

    private static final String OutputFolder = "converted/new-options";

    // DocLang

    @Test
    public void convertToDocLangMarkupTest() throws ApiException {
        convertToDocLang("dclg");
    }

    @Test
    public void convertToDocLangArchiveTest() throws ApiException {
        convertToDocLang("dclx");
    }

    private void convertToDocLang(String format) throws ApiException {
        DocLangConvertOptions convertOptions = new DocLangConvertOptions();
        convertOptions.setIncludeLocations(true);

        List<StoredConvertedResult> result = convert(TestFiles.OnePageDocx.getPath(), format,
                OutputFolder + "/" + format, null, convertOptions);

        assertEquals("one-page." + format, result.get(0).getName());
        assertTrue(result.get(0).getSize() > 0);
    }

    @Test
    public void convertFromDocLangMarkupToPdfTest() throws ApiException {
        convertFromDocLang("dclg", "pdf");
    }

    @Test
    public void convertFromDocLangMarkupToMarkdownTest() throws ApiException {
        convertFromDocLang("dclg", "md");
    }

    @Test
    public void convertFromDocLangArchiveToDocxTest() throws ApiException {
        convertFromDocLang("dclx", "docx");
    }

    private void convertFromDocLang(String docLang, String format) throws ApiException {
        List<StoredConvertedResult> docLangResult = convert(TestFiles.OnePageDocx.getPath(), docLang,
                OutputFolder + "/" + docLang, null, null);

        List<StoredConvertedResult> back = convert(docLangResult.get(0).getPath(), format,
                OutputFolder + "/" + docLang + "-" + format, new DocLangLoadOptions(), null);

        assertTrue(back.get(0).getSize() > 0);
        assertTrue(back.get(0).getName(), back.get(0).getName().endsWith("." + format));
    }

    @Test
    public void docLangArchiveWithPageImagesIsLargerTest() throws ApiException {
        List<StoredConvertedResult> plain = convert(TestFiles.OnePageDocx.getPath(), "dclx",
                OutputFolder + "/dclx-plain", null, null);

        DocLangConvertOptions convertOptions = new DocLangConvertOptions();
        convertOptions.setIncludePageImages(true);
        List<StoredConvertedResult> withImages = convert(TestFiles.OnePageDocx.getPath(), "dclx",
                OutputFolder + "/dclx-images", null, convertOptions);

        assertTrue(withImages.get(0).getSize() > plain.get(0).getSize());
    }

    @Test
    public void docLangMarkupWithPageImagesIsRejectedTest() {
        DocLangConvertOptions convertOptions = new DocLangConvertOptions();
        convertOptions.setIncludePageImages(true);

        assertBadRequest(TestFiles.OnePageDocx.getPath(), "dclg", OutputFolder + "/dclg-invalid", null, convertOptions);
    }

    // Markdown

    @Test
    public void markdownImagesAsSeparateFilesTest() throws ApiException, IOException {
        WordProcessingConvertOptions convertOptions = new WordProcessingConvertOptions();
        convertOptions.setMarkdownOptions(new MarkdownConvertOptions().exportImagesAsBase64(false));

        List<StoredConvertedResult> result = convert(TestFiles.OnePageDocx.getPath(), "md",
                OutputFolder + "/md-images", null, convertOptions);

        assertEquals("one-page.md", result.get(0).getName());
        assertTrue("No image files returned", result.size() > 1);

        String markdown = downloadText(result.get(0).getPath());
        assertFalse(markdown.contains("data:image"));
        for (StoredConvertedResult image : result.subList(1, result.size())) {
            assertTrue(image.getName(), image.getName().matches("^one-page-image\\d+\\.\\w+$"));
            assertTrue(image.getName(), markdown.contains(image.getName()));
        }
    }

    @Test
    public void markdownImagesAsBase64Test() throws ApiException, IOException {
        WordProcessingConvertOptions convertOptions = new WordProcessingConvertOptions();
        convertOptions.setMarkdownOptions(new MarkdownConvertOptions().exportImagesAsBase64(true));

        List<StoredConvertedResult> result = convert(TestFiles.OnePageDocx.getPath(), "md",
                OutputFolder + "/md-base64", null, convertOptions);

        assertEquals(1, result.size());
        assertTrue(downloadText(result.get(0).getPath()).contains("data:image"));
    }

    // Email

    @Test
    public void emailMergeAttachmentsGivesOnePdfTest() throws ApiException {
        EmailLoadOptions loadOptions = new EmailLoadOptions();
        loadOptions.setMergeAttachments(true);
        loadOptions.setPageLayout(EmailLoadOptions.PageLayoutEnum.SCALETOPAGEWIDTH);

        List<StoredConvertedResult> result = convert(TestFiles.EmailWithAttachments.getPath(), "pdf",
                OutputFolder + "/email-merged", loadOptions, null);

        assertEquals(1, result.size());
        assertEquals("with-attachments.pdf", result.get(0).getName());
    }

    @Test
    public void emailMergeAttachmentsToDocxIsRejectedTest() {
        EmailLoadOptions loadOptions = new EmailLoadOptions();
        loadOptions.setMergeAttachments(true);

        assertBadRequest(TestFiles.EmailWithAttachments.getPath(), "docx", OutputFolder + "/email-merged-invalid",
                loadOptions, null);
    }

    // Presentation slideshow

    @Test
    public void slideShowIsOneSelfContainedPageTest() throws ApiException, IOException {
        WebConvertOptions convertOptions = new WebConvertOptions();
        convertOptions.setSlideShow(true);

        List<StoredConvertedResult> result = convert(TestFiles.PptxWithNotes.getPath(), "html",
                OutputFolder + "/slideshow", null, convertOptions);

        assertEquals(1, result.size());
        assertTrue(downloadText(result.get(0).getPath()).toLowerCase().contains("<script"));
    }

    @Test
    public void slideShowWithUsePdfIsRejectedTest() {
        WebConvertOptions convertOptions = new WebConvertOptions();
        convertOptions.setSlideShow(true);
        convertOptions.setUsePdf(true);

        assertBadRequest(TestFiles.PptxWithNotes.getPath(), "html", OutputFolder + "/slideshow-invalid",
                null, convertOptions);
    }

    // CAD

    @Test
    public void cadLayoutScopeLimitsTheOutputTest() throws ApiException {
        StoredConvertedResult model = convertCadScope(CadLoadOptions.LayoutScopeEnum.MODEL);
        StoredConvertedResult both = convertCadScope(CadLoadOptions.LayoutScopeEnum.BOTH);

        assertTrue(model.getSize() < both.getSize());
    }

    private StoredConvertedResult convertCadScope(CadLoadOptions.LayoutScopeEnum scope) throws ApiException {
        CadLoadOptions loadOptions = new CadLoadOptions();
        loadOptions.setLayoutScope(scope);

        List<StoredConvertedResult> result = convert(TestFiles.DwgThreeLayouts.getPath(), "pdf",
                OutputFolder + "/cad-" + scope.getValue(), loadOptions, null);

        assertEquals(1, result.size());
        return result.get(0);
    }

    // SVG

    @Test
    public void svgLoadOptionsAreAppliedTest() throws ApiException, IOException {
        String svg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"100\" height=\"50\">"
                + "<rect width=\"100\" height=\"50\" fill=\"red\"/></svg>";
        Path dir = Files.createTempDirectory("svg");
        File svgFile = Files.write(dir.resolve("square.svg"), svg.getBytes(StandardCharsets.UTF_8)).toFile();

        SvgLoadOptions loadOptions = new SvgLoadOptions();
        loadOptions.setFormat("svg");
        loadOptions.setMinimumWidth(1600);
        loadOptions.setMinimumHeight(800);
        loadOptions.setSkipExternalResources(true);

        File result = convertApi.convertDocumentDirect(
                new ConvertDocumentDirectRequest("png", svgFile, null, null, loadOptions, null));

        byte[] png = Files.readAllBytes(result.toPath());
        assertEquals("PNG", new String(png, 1, 3, StandardCharsets.US_ASCII));
        // IHDR starts at byte 16: width is a big-endian 32-bit integer.
        int width = ((png[16] & 0xff) << 24) | ((png[17] & 0xff) << 16) | ((png[18] & 0xff) << 8) | (png[19] & 0xff);
        assertTrue("PNG width is " + width, width >= 1600);
    }

    // Serialization of the new properties

    @Test
    public void newPropertiesAreSerializedTest() {
        JSON json = new JSON();

        ConvertSettings settings = new ConvertSettings();
        settings.setFilePath("a.dwg");
        settings.setFormat("html");
        settings.setLoadOptions(new CadLoadOptions().layoutScope(CadLoadOptions.LayoutScopeEnum.LAYOUTS));
        settings.setConvertOptions(new WebConvertOptions().slideShow(true));
        String settingsJson = json.serialize(settings);
        assertTrue(settingsJson, settingsJson.contains("\"layoutScope\":\"Layouts\""));
        assertTrue(settingsJson, settingsJson.contains("\"slideShow\":true"));

        assertTrue(json.serialize(new FinanceLoadOptions().skipExternalResources(false))
                .contains("\"skipExternalResources\":false"));
        assertTrue(json.serialize(new ThreeDLoadOptions().skipExternalResources(false))
                .contains("\"skipExternalResources\":false"));

        String emailJson = json.serialize(new EmailLoadOptions()
                .mergeAttachments(true)
                .pageLayout(EmailLoadOptions.PageLayoutEnum.SCALETOPAGEHEIGHT));
        assertTrue(emailJson, emailJson.contains("\"mergeAttachments\":true"));
        assertTrue(emailJson, emailJson.contains("\"pageLayout\":\"ScaleToPageHeight\""));

        String wordJson = json.serialize(new WordProcessingConvertOptions()
                .markdownOptions(new MarkdownConvertOptions().exportImagesAsBase64(false)));
        assertTrue(wordJson, wordJson.contains("\"markdownOptions\":{\"exportImagesAsBase64\":false}"));

        String docLangJson = json.serialize(new DocLangConvertOptions()
                .includeLocations(false)
                .includePageImages(true));
        assertTrue(docLangJson, docLangJson.contains("\"includeLocations\":false"));
        assertTrue(docLangJson, docLangJson.contains("\"includePageImages\":true"));

        String svgJson = json.serialize(new SvgLoadOptions().minimumWidth(10).cropToContentBounds(true));
        assertTrue(svgJson, svgJson.contains("\"minimumWidth\":10"));
        assertTrue(svgJson, svgJson.contains("\"cropToContentBounds\":true"));

        EmailLoadOptions parsed = json.deserialize("{\"pageLayout\":\"ScaleToPageWidth\",\"mergeAttachments\":true}",
                EmailLoadOptions.class);
        assertEquals(EmailLoadOptions.PageLayoutEnum.SCALETOPAGEWIDTH, parsed.getPageLayout());
        assertEquals(Boolean.TRUE, parsed.getMergeAttachments());
    }

    // Helpers

    private List<StoredConvertedResult> convert(String filePath, String format, String outputPath,
            LoadOptions loadOptions, ConvertOptions convertOptions) throws ApiException {
        ConvertSettings settings = new ConvertSettings();
        settings.setFilePath(filePath);
        settings.setFormat(format);
        settings.setOutputPath(outputPath);
        settings.setLoadOptions(loadOptions);
        settings.setConvertOptions(convertOptions);

        List<StoredConvertedResult> result = convertApi.convertDocument(new ConvertDocumentRequest(settings));

        assertNotNull(result);
        assertTrue(filePath + " -> " + format, result.size() > 0);
        return result;
    }

    private void assertBadRequest(String filePath, String format, String outputPath,
            LoadOptions loadOptions, ConvertOptions convertOptions) {
        try {
            convert(filePath, format, outputPath, loadOptions, convertOptions);
            fail("Expected ApiException was not thrown.");
        } catch (ApiException ex) {
            assertEquals(ex.getMessage(), 400, ex.getCode());
        }
    }

    private String downloadText(String path) throws ApiException, IOException {
        File file = fileApi.downloadFile(new DownloadFileRequest(path, null, null));
        return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
    }
}
