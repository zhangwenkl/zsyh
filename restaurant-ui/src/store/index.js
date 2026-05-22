import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    token: localStorage.getItem('token') || '',
    staff: JSON.parse(localStorage.getItem('staff') || '{}')
  },
  mutations: {
    SET_TOKEN(state, token) {
      state.token = token
      localStorage.setItem('token', token)
    },
    SET_STAFF(state, staff) {
      state.staff = staff
      localStorage.setItem('staff', JSON.stringify(staff))
    },
    LOGOUT(state) {
      state.token = ''
      state.staff = {}
      localStorage.removeItem('token')
      localStorage.removeItem('staff')
    }
  },
  actions: {
    login({ commit }, data) {
      commit('SET_TOKEN', data.token)
      commit('SET_STAFF', data.staff)
    },
    logout({ commit }) {
      commit('LOGOUT')
    }
  }
})
