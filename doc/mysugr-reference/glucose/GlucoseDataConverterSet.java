package com.mysugr.bluecandy.service.glucose;

import com.mysugr.bluecandy.api.gatt.dataconverters.DataConverterSet;
import com.mysugr.bluecandy.api.gatt.dataconverters.DateTime;
import com.mysugr.bluecandy.converter.racp.RacpDataConverter;
import com.mysugr.bluecandy.converter.racp.RacpValue;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContext;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementContextDataConverter;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementDataConverter;
import com.mysugr.bluecandy.service.glucose.glucosemeassurement.GlucoseMeasurementValue;
import kotlin.Metadata;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.m0;

/* JADX INFO: compiled from: r8-map-id-a1e9eb31550068af28272a485988fd14b3221f3a1469949c18ee5e4131f534c4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"Lcom/mysugr/bluecandy/service/glucose/GlucoseDataConverterSet;", "Lcom/mysugr/bluecandy/api/gatt/dataconverters/DataConverterSet;", "<init>", "()V", "onCreate", "", "shared-android.mysugr.bluecandy.bluecandy-service.bluecandy-service-glucose"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlucoseDataConverterSet extends DataConverterSet {
    @Override // com.mysugr.bluecandy.api.gatt.dataconverters.DataConverterSet
    public void onCreate() {
        m0 m0Var = l0.f21765a;
        add(m0Var.b(GlucoseMeasurementValue.class), new GlucoseMeasurementDataConverter(get(m0Var.b(DateTime.class))));
        add(m0Var.b(GlucoseMeasurementContext.class), new GlucoseMeasurementContextDataConverter());
        add(m0Var.b(RacpValue.class), new RacpDataConverter(get(m0Var.b(DateTime.class))));
    }
}
