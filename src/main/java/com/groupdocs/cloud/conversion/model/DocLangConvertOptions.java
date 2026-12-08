/**
 * --------------------------------------------------------------------------------------------------------------------
 * <copyright company="Aspose Pty Ltd" file="DocLangConvertOptions.java">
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

package com.groupdocs.cloud.conversion.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.groupdocs.cloud.conversion.model.ConvertOptions;
import com.groupdocs.cloud.conversion.model.WatermarkOptions;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.IOException;
import java.util.List;

/**
 * Options for conversion to DocLang: bare DocLang markup (dclg) or a DocLang archive with pictures (dclx). DocLang describes the document structure and text for LLM and RAG pipelines. Watermarks are not supported.
 */
@ApiModel(description = "Options for conversion to DocLang: bare DocLang markup (dclg) or a DocLang archive with pictures (dclx). DocLang describes the document structure and text for LLM and RAG pipelines. Watermarks are not supported.")
public class DocLangConvertOptions extends ConvertOptions {
  @SerializedName("includeLocations")
  private Boolean includeLocations = null;

  @SerializedName("includePageImages")
  private Boolean includePageImages = null;

  public DocLangConvertOptions includeLocations(Boolean includeLocations) {
    this.includeLocations = includeLocations;
    return this;
  }

   /**
   * Write where each element is on its page. Default: true
   * @return includeLocations
  **/
  @ApiModelProperty(required = true, value = "Write where each element is on its page. Default: true")
  public Boolean getIncludeLocations() {
    return includeLocations;
  }

  public void setIncludeLocations(Boolean includeLocations) {
    this.includeLocations = includeLocations;
  }

  public DocLangConvertOptions includePageImages(Boolean includePageImages) {
    this.includePageImages = includePageImages;
    return this;
  }

   /**
   * Add a picture of every page to the archive. Only for dclx: requesting page pictures with dclg fails the request. Default: false
   * @return includePageImages
  **/
  @ApiModelProperty(required = true, value = "Add a picture of every page to the archive. Only for dclx: requesting page pictures with dclg fails the request. Default: false")
  public Boolean getIncludePageImages() {
    return includePageImages;
  }

  public void setIncludePageImages(Boolean includePageImages) {
    this.includePageImages = includePageImages;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DocLangConvertOptions docLangConvertOptions = (DocLangConvertOptions) o;
    return Objects.equals(this.includeLocations, docLangConvertOptions.includeLocations) &&
        Objects.equals(this.includePageImages, docLangConvertOptions.includePageImages) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(includeLocations, includePageImages, super.hashCode());
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DocLangConvertOptions {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    includeLocations: ").append(toIndentedString(includeLocations)).append("\n");
    sb.append("    includePageImages: ").append(toIndentedString(includePageImages)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

}

