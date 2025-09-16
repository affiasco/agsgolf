<template>
  <div id="form-container">
    <div id="clear-data">
      <button class="btn btn-secondary btn-sm" @click="clearData">Clear Data Fields</button>
    </div>
    <form @submit.prevent="submitForm">
      <div>
        <label for="add" class="form-label">Product name: </label>
        <input
          type="text"
          class="form-control"
          :class="{ 'is-invalid': v$.productName.$error }"
          @blur="() => handleFieldBlur('productName', checkName)"
          v-model="productName"
          placeholder="if item exists in database associated data will populate"
        />
        <div v-if="v$.productName.$error" class="invalid-feedback">Product name is required.</div>
      </div>

      <div id="prod-type">
        <div>What type of product are you adding?</div>

        <label>
          <input type="radio" name="product" value="accessory" v-model="selectType" />
          Accessory </label
        ><br />

        <label>
          <input type="radio" name="product" value="golf-club" v-model="selectType" />
          Golf Club </label
        ><br />

        <div>
          <div v-if="selectType === 'accessory'">
            <div>
              <div>What type of accessory are you adding?</div>
              <label>
                <input type="radio" name="accessory-type" value="APPAREL" v-model="accessoryType" />
                Apparel </label
              ><br />

              <label>
                <input type="radio" name="accessory-type" value="BALLS" v-model="accessoryType" />
                Balls </label
              ><br />

              <label>
                <input type="radio" name="accessory-type" value="TEES" v-model="accessoryType" />
                Tees </label
              ><br />

              <label>
                <input type="radio" name="accessory-type" value="GLOVES" v-model="accessoryType" />
                Gloves </label
              ><br />

              <label>
                <input type="radio" name="accessory-type" value="GPS" v-model="accessoryType" />
                GPS </label
              ><br />
            </div>
          </div>

          <div v-if="selectType === 'golf-club'">
            <div>
              <div>What type of club are you adding?</div>
              <label>
                <input type="radio" name="golf-club-type" value="DRIVER" v-model="clubType" />
                Driver </label
              ><br />

              <label>
                <input type="radio" name="golf-club-type" value="WOOD" v-model="clubType" />
                Wood </label
              ><br />

              <label>
                <input type="radio" name="golf-club-type" value="HYBRID" v-model="clubType" />
                Hybrid </label
              ><br />

              <label>
                <input type="radio" name="golf-club-type" value="IRON" v-model="clubType" />
                Iron </label
              ><br />

              <label>
                <input type="radio" name="golf-club-type" value="WEDGE" v-model="clubType" />
                Wedge </label
              ><br />

              <label>
                <input type="radio" name="golf-club-type" value="PUTTER" v-model="clubType" />
                Putter </label
              ><br />
            </div>

            <div>
              <div>What type of shaft type is the club?</div>
              <label>
                <input type="radio" name="golf-club-shaft-type" value="STIFF" v-model="shaftType" />
                Stiff </label
              ><br />

              <label>
                <input
                  type="radio"
                  name="golf-club-shaft-type"
                  value="REGULAR"
                  v-model="shaftType"
                />
                Regular </label
              ><br />

              <label>
                <input type="radio" name="golf-club-shaft-type" value="FLEX" v-model="shaftType" />
                Flex </label
              ><br />
            </div>
            <div>
              <label for="club-loft" class="form-label">Club Loft:</label>
              <input
                type="number"
                class="form-control"
                :class="{ 'is-invalid': v$.clubLoft.$error }"
                @blur="() => handleFieldBlur('clubLoft')"
                v-model="clubLoft"
              />
              <div v-if="v$.clubLoft.$error" class="invalid-feedback">
                Product description is required.
              </div>
            </div>

            <div>
              <label for="club-length" class="form-label">Club Length:</label>
              <input
                type="number"
                class="form-control"
                :class="{ 'is-invalid': v$.clubLength.$error }"
                @blur="() => handleFieldBlur('clubLength')"
                v-model="clubLength"
              />
              <div v-if="v$.clubLength.$error" class="invalid-feedback">
                Product description is required.
              </div>
            </div>
          </div>
        </div>
      </div>

      <div>
        <label for="add" class="form-label">Product description: </label>
        <textarea
          type="text"
          class="form-control"
          rows="3"
          :class="{ 'is-invalid': v$.productDescription.$error }"
          @blur="() => handleFieldBlur('productDescription')"
          v-model="productDescription"
        ></textarea>
        <div v-if="v$.productDescription.$error" class="invalid-feedback">
          Product description is required.
        </div>
      </div>

      <div>
        <label for="add" class="form-label">How many:</label>
        <input
          type="number"
          min="0"
          step="1"
          class="form-control"
          :class="{ 'is-invalid': v$.productStock.$error }"
          @blur="() => handleFieldBlur('productStock')"
          v-model="productStock"
        />
        <div v-if="v$.productStock.$error" class="invalid-feedback">Product stock is required.</div>
      </div>

      <div>
        <label for="add" class="form-label">Price:</label>
        <input
          type="number"
          min="0"
          step="0.01"
          class="form-control"
          :class="{ 'is-invalid': v$.productPrice.$error }"
          @blur="() => handleFieldBlur('productPrice')"
          v-model="productPrice"
        />
        <div v-if="v$.productPrice.$error" class="invalid-feedback">Product stock is required.</div>
      </div>

      <div>
        <div v-if="successfullyAdded" class="new-up-prod">Product Added!</div>
        <div v-if="successfullyUpdated" class="new-up-prod">Product Updated!</div>
      </div>

      <div id="btn-wrapper">
        <button class="btn btn-success">Submit Product</button>
      </div>
    </form>
  </div>
</template>

<script setup lang="ts">
import { ref, inject, type Ref } from 'vue'
import { useVuelidate } from '@vuelidate/core'
import { required, requiredIf } from '@vuelidate/validators'

import { checkProductForId, saveProduct, isGolfClub } from '../../helpers/productHelpers'
import type { GolfClub, Accessory } from '@/types/product.type'

const productData = inject<Ref<GolfClub[] | Accessory[]>>('productData')

if (!productData || productData.value === null) {
  throw new Error('Product data not provided or is null')
}

const selectType = ref('accessory')
const productName = ref('')
const productDescription = ref('')
const productStock = ref('')
const productPrice = ref('')
const accessoryType = ref('APPAREL')
const clubType = ref('DRIVER')
const shaftType = ref('STIFF')
const clubLoft = ref('')
const clubLength = ref('')
const successfullyAdded = ref(false)
const successfullyUpdated = ref(false)

const rules = {
  productName: { required },
  productDescription: { required },
  productStock: { required },
  productPrice: { required },
  accessoryType: {
    required: requiredIf(() => selectType.value === 'accessory'),
  },
  clubType: {
    required: requiredIf(() => selectType.value === 'golf-club'),
  },
  shaftType: {
    required: requiredIf(() => selectType.value === 'golf-club'),
  },
  clubLoft: {
    required: requiredIf(() => selectType.value === 'golf-club'),
  },
  clubLength: {
    required: requiredIf(() => selectType.value === 'golf-club'),
  },
}

const v$ = useVuelidate(rules, {
  productName,
  productDescription,
  productStock,
  productPrice,
  accessoryType,
  clubType,
  shaftType,
  clubLoft,
  clubLength,
})

function handleFieldBlur(field: keyof typeof v$.value, callback?: () => void) {
  v$.value[field].$touch()
  if (callback) callback()
}

async function submitForm() {
  v$.value.$touch()
  if (v$.value.$invalid) {
    console.warn('Form is invald')
    return
  }

  const basePayload = {
    productName: productName.value,
    productDescription: productDescription.value,
    productStock: Number(productStock.value),
    productPrice: Number(productPrice.value),
  }

  let endpoint = ''
  let finalPayload = {}

  if (selectType.value === 'accessory') {
    endpoint = 'accessory'
    finalPayload = {
      ...basePayload,
      accessoryType: accessoryType.value,
    }
  } else if (selectType.value === 'golf-club') {
    endpoint = 'golfclub'
    finalPayload = {
      ...basePayload,
      clubType: clubType.value,
      shaftType: shaftType.value,
      clubLoft: Number(clubLoft.value),
      clubLength: Number(clubLength.value),
    }
  }

  const productId = await checkProductForId(productName.value)

  try {
    const statusCode = await saveProduct(endpoint, finalPayload, productId)

    if (statusCode === 201) {
      successfullyAdded.value = true
      successfullyUpdated.value = false
    }

    if (statusCode === 200) {
      successfullyAdded.value = false
      successfullyUpdated.value = true
    }
  } catch (error) {
    console.error('fetch error:', error)
  }
}

async function checkName() {
  const productId = await checkProductForId(productName.value)

  if (productId) {
    const specificProduct = productData!.value.find(
      (p) => p.productName.toLowerCase().trim() === productName.value.toLowerCase().trim(),
    )
    productDescription.value = specificProduct!.productDescription
    productPrice.value = specificProduct!.productPrice.toString()
    productStock.value = specificProduct!.productStock.toString()

    if (specificProduct && isGolfClub(specificProduct)) {
      selectType.value = 'golf-club'
      clubType.value = specificProduct!.clubType
      shaftType.value = specificProduct!.shaftType
      clubLoft.value = specificProduct!.clubLoft.toString()
      clubLength.value = specificProduct!.clubLength.toString()
      successfullyAdded.value = false
      successfullyUpdated.value = false
    } else {
      selectType.value = 'accessory'
      accessoryType.value = specificProduct!.accessoryType
      successfullyAdded.value = false
      successfullyUpdated.value = false
    }
  } else {
    productDescription.value = ''
    productPrice.value = ''
    productStock.value = ''
    selectType.value = 'accessory'
    accessoryType.value = 'APPAREL'
    successfullyAdded.value = false
    successfullyUpdated.value = false
  }
}

function clearData() {
  productName.value = ''
  productDescription.value = ''
  productStock.value = ''
  productPrice.value = ''
  accessoryType.value = 'APPAREL'
  clubType.value = 'DRIVER'
  shaftType.value = 'STIFF'
  clubLoft.value = ''
  clubLength.value = ''
  selectType.value = 'accessory'
  successfullyAdded.value = false
  successfullyUpdated.value = false
  v$.value.$reset()
}
</script>

<style scoped lang="scss">
#form-container {
  display: flex;
  justify-content: center;
  flex-direction: column;
  align-items: center;
}

#clear-data {
  align-self: flex-start;
  margin: 0 0 1rem 12rem;
}

form {
  display: flex;
  flex-direction: column;
  align-content: center;
  width: 75%;
  border: 1px solid black;
  border-radius: 10px;
  padding: 1rem;
  margin: 0 1rem 3rem 1rem;

  label {
    margin: 0.2rem;
  }

  #prod-type {
    margin: 0.5rem;
  }
}

.new-up-prod {
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 1.5rem;
  padding-top: 1rem;
  color: green;
}

#btn-wrapper {
  display: flex;
  justify-content: center;
  padding: 0.5rem;
  margin: 1rem;
}
</style>
