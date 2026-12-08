/**
 * --------------------------------------------------------------------------------------------------------------------
 * <copyright company="Aspose Pty Ltd" file="SvgLoadOptions.java">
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
import com.groupdocs.cloud.conversion.model.LoadOptions;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.IOException;

/**
 * Options for loading SVG and SVGZ documents
 */
@ApiModel(description = "Options for loading SVG and SVGZ documents")
public class SvgLoadOptions extends LoadOptions {
  @SerializedName("minimumWidth")
  private Integer minimumWidth = null;

  @SerializedName("minimumHeight")
  private Integer minimumHeight = null;

  @SerializedName("cropToContentBounds")
  private Boolean cropToContentBounds = null;

  @SerializedName("skipExternalResources")
  private Boolean skipExternalResources = null;

  public SvgLoadOptions minimumWidth(Integer minimumWidth) {
    this.minimumWidth = minimumWidth;
    return this;
  }

   /**
   * Minimum width of the rendered image when converting to raster formats. Default: 800
   * @return minimumWidth
  **/
  @ApiModelProperty(required = true, value = "Minimum width of the rendered image when converting to raster formats. Default: 800")
  public Integer getMinimumWidth() {
    return minimumWidth;
  }

  public void setMinimumWidth(Integer minimumWidth) {
    this.minimumWidth = minimumWidth;
  }

  public SvgLoadOptions minimumHeight(Integer minimumHeight) {
    this.minimumHeight = minimumHeight;
    return this;
  }

   /**
   * Minimum height of the rendered image when converting to raster formats. Default: 600
   * @return minimumHeight
  **/
  @ApiModelProperty(required = true, value = "Minimum height of the rendered image when converting to raster formats. Default: 600")
  public Integer getMinimumHeight() {
    return minimumHeight;
  }

  public void setMinimumHeight(Integer minimumHeight) {
    this.minimumHeight = minimumHeight;
  }

  public SvgLoadOptions cropToContentBounds(Boolean cropToContentBounds) {
    this.cropToContentBounds = cropToContentBounds;
    return this;
  }

   /**
   * Crop the SVG bounding box to the content bounds before conversion. Default: false
   * @return cropToContentBounds
  **/
  @ApiModelProperty(required = true, value = "Crop the SVG bounding box to the content bounds before conversion. Default: false")
  public Boolean getCropToContentBounds() {
    return cropToContentBounds;
  }

  public void setCropToContentBounds(Boolean cropToContentBounds) {
    this.cropToContentBounds = cropToContentBounds;
  }

  public SvgLoadOptions skipExternalResources(Boolean skipExternalResources) {
    this.skipExternalResources = skipExternalResources;
    return this;
  }

   /**
   * If true, external resources referenced by the document are not loaded. Local files are never loaded, and remote resources only from public addresses. Default: true
   * @return skipExternalResources
  **/
  @ApiModelProperty(required = true, value = "If true, external resources referenced by the document are not loaded. Local files are never loaded, and remote resources only from public addresses. Default: true")
  public Boolean getSkipExternalResources() {
    return skipExternalResources;
  }

  public void setSkipExternalResources(Boolean skipExternalResources) {
    this.skipExternalResources = skipExternalResources;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SvgLoadOptions svgLoadOptions = (SvgLoadOptions) o;
    return Objects.equals(this.minimumWidth, svgLoadOptions.minimumWidth) &&
        Objects.equals(this.minimumHeight, svgLoadOptions.minimumHeight) &&
        Objects.equals(this.cropToContentBounds, svgLoadOptions.cropToContentBounds) &&
        Objects.equals(this.skipExternalResources, svgLoadOptions.skipExternalResources) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(minimumWidth, minimumHeight, cropToContentBounds, skipExternalResources, super.hashCode());
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SvgLoadOptions {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    minimumWidth: ").append(toIndentedString(minimumWidth)).append("\n");
    sb.append("    minimumHeight: ").append(toIndentedString(minimumHeight)).append("\n");
    sb.append("    cropToContentBounds: ").append(toIndentedString(cropToContentBounds)).append("\n");
    sb.append("    skipExternalResources: ").append(toIndentedString(skipExternalResources)).append("\n");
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

