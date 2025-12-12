<template>
  <div class="table-page-search-wrapper">
    <a-form layout="inline" @keyup.enter.native="searchQuery">
      <a-row :gutter="24">
        <a-col :span="6">
          <a-form-item label="日期">
            <a-date-picker 
              v-model="queryParam.summaryDate" 
              placeholder="请选择日期" 
              style="width: 100%"
              format="YYYY-MM-DD"
            />
          </a-form-item>
        </a-col>
        <a-col :span="6">
          <a-form-item label="日期范围">
            <a-range-picker 
              v-model="queryParam.dateRange" 
              style="width: 100%"
              format="YYYY-MM-DD"
            />
          </a-form-item>
        </a-col>
        <a-col :span="6">
          <span style="float: left; overflow: hidden;" class="table-page-search-submitButtons">
            <a-button type="primary" @click="searchQuery" icon="search">查询</a-button>
            <a-button type="primary" @click="searchReset" icon="reload" style="margin-left: 8px">重置</a-button>
          </span>
        </a-col>
      </a-row>
    </a-form>
  </div>
</template>

<script>
export default {
  name: 'XcDailySummarySearchForm',
  data() {
    return {
      queryParam: {}
    }
  },
  methods: {
    searchQuery() {
      this.$emit('search', this.queryParam);
    },
    searchReset() {
      this.queryParam = {};
      this.$emit('reset');
    }
  }
}
</script>