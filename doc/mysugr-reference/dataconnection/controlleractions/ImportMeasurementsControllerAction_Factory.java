package com.mysugr.logbook.feature.glucometer.generic.dataconnection.controlleractions;

import com.mysugr.logbook.common.glucometer.api.dataconnection.GlucoseReadingImporterFactory;
import com.mysugr.logbook.feature.glucometer.generic.dataconnection.glucosereading.GlucoseReadingExtractor;
import ys.d;
import ys.g;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes4.dex */
public final class ImportMeasurementsControllerAction_Factory implements d {
    private final g glucometerReadingImporterFactoryProvider;
    private final g glucoseReadingExtractorProvider;

    private ImportMeasurementsControllerAction_Factory(g gVar, g gVar2) {
        this.glucoseReadingExtractorProvider = gVar;
        this.glucometerReadingImporterFactoryProvider = gVar2;
    }

    public static ImportMeasurementsControllerAction_Factory create(g gVar, g gVar2) {
        return new ImportMeasurementsControllerAction_Factory(gVar, gVar2);
    }

    public static ImportMeasurementsControllerAction newInstance(GlucoseReadingExtractor glucoseReadingExtractor, GlucoseReadingImporterFactory glucoseReadingImporterFactory) {
        return new ImportMeasurementsControllerAction(glucoseReadingExtractor, glucoseReadingImporterFactory);
    }

    @Override // kt.a
    public ImportMeasurementsControllerAction get() {
        return newInstance((GlucoseReadingExtractor) this.glucoseReadingExtractorProvider.get(), (GlucoseReadingImporterFactory) this.glucometerReadingImporterFactoryProvider.get());
    }
}
