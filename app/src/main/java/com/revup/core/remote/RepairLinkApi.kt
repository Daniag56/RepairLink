package com.revup.core.remote

import com.revup.features.auth.data.remote.RepairLinkAuthApi
import com.revup.features.miscitas.data.remote.RepairLinkCitasApi
import com.revup.features.miscoches.data.remote.RepairLinkCochesApi
import com.revup.features.talleres.data.remote.RepairLinkTalleresApi

interface RepairLinkApi: RepairLinkAuthApi, RepairLinkTalleresApi, RepairLinkCitasApi, RepairLinkCochesApi
