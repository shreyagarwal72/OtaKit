/*
 * Copyright (C) 2026 OtaKit
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.shrey.otakit.ota.engine

import com.shrey.otakit.core.model.OtaRequest
import com.shrey.otakit.core.model.OtaUpdate

/**
 * Repository for OTA update fetching only.
 * Device catalog and favorites management live in [DeviceRepository].
 */
interface OtaRepository {
    suspend fun fetchOtaUpdate(request: OtaRequest): Result<List<OtaUpdate>>
    suspend fun fetchChangelog(panelUrl: String): Result<String>
}
