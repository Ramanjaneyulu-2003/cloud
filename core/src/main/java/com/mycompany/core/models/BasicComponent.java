package com.mycompany.core.models;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = Resource.class,
        adapters = {ComponentExporter.class},
        resourceType = BasicComponent.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
@Exporter(
        name = ExporterConstants.SLING_MODEL_EXPORTER_NAME,
        extensions = ExporterConstants.SLING_MODEL_EXTENSION
)
public class BasicComponent implements ComponentExporter {

    protected static final String RESOURCE_TYPE = "myspa/components/basic";

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String path;


    public String getTitle() {
        return title;
    }

    public String getPath() {
        return path;
    }

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}